# Lab 4 – Google Maps & Location

Shows a Google Map that follows the user's current location. Every 10 seconds the app gets a high-accuracy location fix, moves a "You are here" marker, and shows the latitude and longitude on screen. A custom button re-centers the camera on the user.

## Key concepts
- `SupportMapFragment` and `OnMapReadyCallback`
- `FusedLocationProviderClient` with `LocationRequest.Builder` and a `LocationCallback`
- Starting and stopping location updates with the lifecycle (`onResume` / `onPause`)
- Runtime location permissions (`ACCESS_FINE_LOCATION`) and `onRequestPermissionsResult`
- Map markers, camera animation, and UI settings (zoom controls)

## Libraries
- Google Play Services Maps (`play-services-maps`)
- Google Play Services Location (`play-services-location`)
- AndroidX AppCompat, ConstraintLayout, Material Components

## How to run
1. Get a Maps SDK for Android API key from the [Google Cloud Console](https://console.cloud.google.com/google/maps-apis).
2. In `app/src/main/res/values/strings.xml`, replace `YOUR_API_KEY_HERE` with your key:
   ```xml
   <string name="google_maps_key">YOUR_API_KEY_HERE</string>
   ```
   Don't commit your real key.
3. Open this folder in Android Studio, sync Gradle, and run it on a device or an emulator with Google Play.
4. Grant location permission. On the emulator, set a location under **Extended Controls → Location**.

![screenshot](screenshot.png)
