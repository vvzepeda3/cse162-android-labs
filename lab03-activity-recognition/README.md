# Lab 3 – Activity Recognition

Detects what the user is doing (walking, running, still, in a vehicle, on a bicycle, tilting, and so on) with Google Play Services, and shows the most likely activity with its confidence and the time of the last update. It also shows the device orientation (portrait, landscape, upside down, or flat).

## Key concepts
- `ActivityRecognitionClient` with `requestActivityUpdates` / `removeActivityUpdates` (every 3 seconds)
- `PendingIntent` that delivers results to a background `IntentService`
- Sending results from the service to the UI with a package-scoped broadcast and a `BroadcastReceiver` (`RECEIVER_NOT_EXPORTED` on Android 13+)
- Runtime permission request for `ACTIVITY_RECOGNITION` (Android 10+)
- `OrientationEventListener` for orientation
- Start/Stop buttons that control detection

## Libraries
- Google Play Services Location (`play-services-location`)
- AndroidX AppCompat, ConstraintLayout, Material Components

## How to run
1. Open this folder in Android Studio and let Gradle sync.
2. Run it on a physical device with Google Play Services (activity detection doesn't work well on an emulator).
3. Grant the physical activity permission, tap **Start Detection**, and walk around.

![screenshot](screenshot.png)
