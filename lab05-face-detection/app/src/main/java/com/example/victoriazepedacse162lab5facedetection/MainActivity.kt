package com.example.victoriazepedacse162lab5facedetection   // <-- use YOUR line

import android.content.ActivityNotFoundException
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.exifinterface.media.ExifInterface
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetectorOptions
import java.io.File

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var tvResult: TextView
    private var photoUri: Uri? = null

    // Sample photos in app/src/main/assets (1, 6 and 10 faces)
    private val samples = listOf("faces_1.jpg", "faces_6.jpg", "faces_10.jpg")
    private var sampleIndex = 0

    // Part 1: open the Camera app; it saves the full-size photo into photoUri
    private val takePicture =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            val uri = photoUri
            if (success && uri != null) {
                showPhoto(uri)
            } else {
                tvResult.text = "No photo taken"
            }
        }

    // Part 1b: pick a photo from the gallery
    private val pickPhoto =
        registerForActivityResult(PickVisualMedia()) { uri ->
            if (uri != null) {
                showPhoto(uri)
            } else {
                tvResult.text = "No photo selected"
            }
        }

    // Part 2: ML Kit face detector
    private val detector = FaceDetection.getClient(
        FaceDetectorOptions.Builder()
            .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_ACCURATE)
            .setMinFaceSize(0.1f)
            .build()
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left + 32, bars.top + 32, bars.right + 32, bars.bottom + 32)
            insets
        }

        imageView = findViewById(R.id.imageView)
        tvResult = findViewById(R.id.tvResult)
        findViewById<Button>(R.id.btnTakePhoto).setOnClickListener { openCamera() }
        findViewById<Button>(R.id.btnChoosePhoto).setOnClickListener {
            pickPhoto.launch(PickVisualMediaRequest(PickVisualMedia.ImageOnly))
        }
        findViewById<Button>(R.id.btnSample).setOnClickListener { showSample() }
    }

    private fun openCamera() {
        // Create an empty file in Android/data/<package>/files/Pictures
        val dir = getExternalFilesDir("Pictures")
        val file = File.createTempFile("JPEG_${System.currentTimeMillis()}_", ".jpg", dir)
        val uri = FileProvider.getUriForFile(this, "$packageName.fileprovider", file)
        photoUri = uri
        try {
            takePicture.launch(uri)
        } catch (e: ActivityNotFoundException) {
            tvResult.text = "No camera app found"
        }
    }

    // Show the photo, then look for faces in it
    private fun showPhoto(uri: Uri) {
        val bitmap = loadBitmap(uri)
        imageView.setImageBitmap(bitmap)
        detectFaces(bitmap)
    }

    // Part 1c: load the next sample photo from the assets folder
    private fun showSample() {
        val name = samples[sampleIndex]
        sampleIndex = (sampleIndex + 1) % samples.size
        val bitmap = assets.open(name).use { BitmapFactory.decodeStream(it) }
        imageView.setImageBitmap(bitmap)
        detectFaces(bitmap)
    }

    // Decode the photo (scaled down) and rotate it upright using its EXIF data
    private fun loadBitmap(uri: Uri): Bitmap {
        val options = BitmapFactory.Options().apply { inSampleSize = 2 }
        val bitmap = contentResolver.openInputStream(uri).use {
            BitmapFactory.decodeStream(it, null, options)!!
        }
        val orientation = contentResolver.openInputStream(uri).use {
            ExifInterface(it!!).getAttributeInt(
                ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL
            )
        }
        val degrees = when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> 90f
            ExifInterface.ORIENTATION_ROTATE_180 -> 180f
            ExifInterface.ORIENTATION_ROTATE_270 -> 270f
            else -> 0f
        }
        if (degrees == 0f) return bitmap
        val matrix = Matrix().apply { postRotate(degrees) }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }

    private fun detectFaces(bitmap: Bitmap) {
        tvResult.text = "Detecting faces..."
        val image = InputImage.fromBitmap(bitmap, 0)
        detector.process(image)
            .addOnSuccessListener { faces ->
                // Draw a red box around every face on a copy of the photo
                val result = bitmap.copy(Bitmap.Config.ARGB_8888, true)
                val canvas = Canvas(result)
                val paint = Paint().apply {
                    color = Color.RED
                    style = Paint.Style.STROKE
                    strokeWidth = result.width / 100f
                }
                for (face in faces) {
                    canvas.drawRect(face.boundingBox, paint)
                }
                imageView.setImageBitmap(result)
                tvResult.text = "Faces found: ${faces.size}"
            }
            .addOnFailureListener { e ->
                Log.e("FaceDetection", "Detection failed", e)
                tvResult.text = "Detection failed: ${e.message}"
            }
    }
}