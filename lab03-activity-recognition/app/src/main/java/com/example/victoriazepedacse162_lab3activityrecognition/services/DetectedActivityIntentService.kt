package com.example.victoriazepedacse162_lab3activityrecognition.services

import android.app.IntentService
import android.content.Intent
import android.util.Log
import com.google.android.gms.location.ActivityRecognitionResult
import com.google.android.gms.location.DetectedActivity

class DetectedActivityIntentService : IntentService("DetectedActivityIntentService") {

    companion object {
        const val TAG = "DetectedActivityIS"
    }

    override fun onHandleIntent(intent: Intent?) {
        // Check if result contains activity recognition data
        if (ActivityRecognitionResult.hasResult(intent)) {
            val result = ActivityRecognitionResult.extractResult(intent!!)
            val detectedActivities = result?.probableActivities

            // Log each detected activity
            detectedActivities?.forEach { activity ->
                Log.d(TAG, "Activity: ${getActivityName(activity.type)} " +
                        "Confidence: ${activity.confidence}")
            }

            // Send broadcast to update UI
            val broadcastIntent = Intent("activity_intent")
            broadcastIntent.setPackage(packageName) // key fix
            broadcastIntent.putParcelableArrayListExtra(
                "activities",
                ArrayList(detectedActivities ?: emptyList())
            )
            sendBroadcast(broadcastIntent)
        }
    }

    // Convert activity type to readable name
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
}