package com.example.victoriazepedacse162_lab3activityrecognition

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import android.view.OrientationEventListener
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.victoriazepedacse162_lab3activityrecognition.services.ActivityDetectionService
import com.google.android.gms.location.DetectedActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvActivity: TextView
    private lateinit var tvConfidence: TextView
    private lateinit var btnStart: Button
    private lateinit var tvOrientation: TextView
    private lateinit var orientationListener: OrientationEventListener
    private lateinit var btnStop: Button
    private lateinit var tvStatus: TextView
    private lateinit var activityDetectionService: ActivityDetectionService

    companion object {
        const val PERMISSION_REQUEST_CODE = 100
    }

    private val activityReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            val activities =
                intent?.getParcelableArrayListExtra<DetectedActivity>("activities")
            activities?.maxByOrNull { it.confidence }?.let { activity ->
                tvActivity.text = getActivityName(activity.type)
                tvConfidence.text = "Confidence: ${activity.confidence}%"
                tvStatus.text = "Status: Last update at " +
                        java.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.getDefault())
                            .format(java.util.Date())
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvActivity = findViewById(R.id.tv_activity)
        tvStatus = findViewById(R.id.tv_status)
        tvConfidence = findViewById(R.id.tv_confidence)
        btnStart = findViewById(R.id.btn_start)
        btnStop = findViewById(R.id.btn_stop)
        tvOrientation = findViewById(R.id.tv_orientation)

        orientationListener = object : OrientationEventListener(this) {
            override fun onOrientationChanged(orientation: Int) {
                if (orientation == ORIENTATION_UNKNOWN) {
                    tvOrientation.text = "Orientation: Flat"
                    return
                }
                val name = when (orientation) {
                    in 315..359, in 0..44 -> "Portrait"
                    in 45..134 -> "Landscape (reverse)"
                    in 135..224 -> "Upside Down"
                    else -> "Landscape"
                }
                tvOrientation.text = "Orientation: $name"
            }
        }

        activityDetectionService = ActivityDetectionService(this)

        requestPermission()

        btnStart.setOnClickListener {
            activityDetectionService.requestActivityUpdatesHandler()
            tvStatus.text = "Status: Detection started, waiting for update..."
            Toast.makeText(this, "Detection started", Toast.LENGTH_SHORT).show()
        }

        btnStop.setOnClickListener {
            activityDetectionService.removeActivityUpdatesHandler()
            tvStatus.text = "Status: Detection stopped"
            Toast.makeText(this, "Detection stopped", Toast.LENGTH_SHORT).show()
        }
    }

    private fun requestPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACTIVITY_RECOGNITION
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.ACTIVITY_RECOGNITION),
                    PERMISSION_REQUEST_CODE
                )
            }
        }
    }

    private fun getActivityName(type: Int): String {
        return when (type) {
            DetectedActivity.IN_VEHICLE -> "In Vehicle"
            DetectedActivity.ON_BICYCLE -> "On Bicycle"
            DetectedActivity.ON_FOOT -> "On Foot"
            DetectedActivity.RUNNING -> "Running"
            DetectedActivity.STILL -> "Still"
            DetectedActivity.TILTING -> "Tilting"
            DetectedActivity.WALKING -> "Walking"
            DetectedActivity.UNKNOWN -> "Unknown"
            else -> "Unknown"
        }
    }

    override fun onResume() {
        super.onResume()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(
                activityReceiver,
                IntentFilter("activity_intent"),
                RECEIVER_NOT_EXPORTED
            )
            if (orientationListener.canDetectOrientation()) {
                orientationListener.enable()
            }
        } else {
            registerReceiver(activityReceiver, IntentFilter("activity_intent"))
        }
    }

    override fun onPause() {
        super.onPause()
        unregisterReceiver(activityReceiver)
        orientationListener.disable()
    }
}