package com.example.vzepeda3cse162lab7qrcode

import android.content.ClipData
import android.content.ClipboardManager
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder

class MainActivity : AppCompatActivity() {

    private val ssid = "DemoNetwork"
    private val password = "demo-password-123"

    private lateinit var ivQrCode: ImageView
    private lateinit var tvResult: TextView
    private lateinit var btnCopy: Button

    private var qrBitmap: Bitmap? = null
    private var lastPassword: String? = null   // password from the last scan

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                bars.left + 48,
                bars.top + 48,
                bars.right + 48,
                bars.bottom + 48
            )
            insets
        }

        ivQrCode = findViewById(R.id.ivQrCode)
        tvResult = findViewById(R.id.tvResult)
        btnCopy = findViewById(R.id.btnCopy)

        findViewById<Button>(R.id.btnGenerate).setOnClickListener {
            generateQrCode()
        }

        findViewById<Button>(R.id.btnScan).setOnClickListener {
            scanQrCode()
        }

        btnCopy.setOnClickListener {
            copyPassword()
        }
    }

    private fun generateQrCode() {

        val wifiText = "WIFI:T:WPA;S:$ssid;P:$password;;"

        val barcodeEncoder = BarcodeEncoder()

        qrBitmap = barcodeEncoder.encodeBitmap(
            wifiText,
            BarcodeFormat.QR_CODE,
            400,
            400
        )

        // Fade the QR code in
        ivQrCode.alpha = 0f
        ivQrCode.setImageBitmap(qrBitmap)
        ivQrCode.animate().alpha(1f).setDuration(500).start()

        // Hide the copy button until we scan again
        btnCopy.visibility = View.GONE
        lastPassword = null

        tvResult.text = "QR code generated. Tap Scan to decode it."
    }

    private fun scanQrCode() {

        val bitmap = qrBitmap

        if (bitmap == null) {
            tvResult.text = "Please generate a QR code first."
            return
        }

        val image = InputImage.fromBitmap(bitmap, 0)

        val options = BarcodeScannerOptions.Builder()
            .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
            .build()

        val scanner = BarcodeScanning.getClient(options)

        scanner.process(image)
            .addOnSuccessListener { barcodes ->

                if (barcodes.isEmpty()) {
                    tvResult.text = "No QR code found."
                    btnCopy.visibility = View.GONE
                    return@addOnSuccessListener
                }

                val barcode = barcodes[0]

                Log.d("QRScan", "Raw value: ${barcode.rawValue}")

                if (barcode.valueType == Barcode.TYPE_WIFI) {

                    val wifi = barcode.wifi

                    tvResult.text =
                        "SSID: ${wifi?.ssid}\nPassword: ${wifi?.password}"

                    // Remember the password and show the copy button
                    lastPassword = wifi?.password
                    btnCopy.visibility = View.VISIBLE

                } else {

                    tvResult.text = "Text: ${barcode.rawValue}"
                    btnCopy.visibility = View.GONE

                }
            }
            .addOnFailureListener { e ->

                Log.e("QRScan", "Scan failed", e)

                tvResult.text = "Error: ${e.message}"
                btnCopy.visibility = View.GONE

            }
    }

    private fun copyPassword() {
        val pw = lastPassword ?: return

        val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("WiFi password", pw))

        Toast.makeText(this, "Password copied!", Toast.LENGTH_SHORT).show()
    }
}