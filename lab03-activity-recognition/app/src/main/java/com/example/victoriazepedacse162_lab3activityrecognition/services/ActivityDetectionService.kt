package com.example.victoriazepedacse162_lab3activityrecognition.services

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.victoriazepedacse162_lab3activityrecognition.utils.Constant
import com.google.android.gms.location.ActivityRecognition
import com.google.android.gms.location.ActivityRecognitionClient

class ActivityDetectionService(private val context: Context) {

    companion object {
        const val TAG = "ActivityDetectionService"
    }

    // Create the activity recognition client
    private val activityRecognitionClient: ActivityRecognitionClient =
        ActivityRecognition.getClient(context)

    // Create the pending intent
    private val pendingIntent: PendingIntent by lazy {
        val intent = Intent(context, DetectedActivityIntentService::class.java)
        PendingIntent.getService(
            context,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
        )
    }

    // Register for activity updates
    fun requestActivityUpdatesHandler() {
        activityRecognitionClient.requestActivityUpdates(
            Constant.DETECTION_INTERVAL_IN_MILLISECONDS, pendingIntent).addOnSuccessListener {
            Log.d(TAG, "Successfully requested activity updates")
        }.addOnFailureListener {
            Log.e(TAG, "Failed to request activity updates: ${it.message}")
        }
    }

    // Deregister activity updates
    fun removeActivityUpdatesHandler() {
        activityRecognitionClient.removeActivityUpdates(pendingIntent)
            .addOnSuccessListener {
                Log.d(TAG, "Successfully removed activity updates")
            }.addOnFailureListener {
                Log.e(TAG, "Failed to remove activity updates: ${it.message}")
            }
    }
}