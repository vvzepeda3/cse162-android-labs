# CSE 162 – Android Development Labs

Seven Android apps written in **Kotlin** for CSE 162 at **UC Merced**. They range from activities and fragments to device sensors, location and maps, on-device machine learning, speech recognition, and calling an LLM over the web. Each lab is a self-contained Android Studio project with its own README.

## Labs

| Lab | Project | Description |
|-----|---------|-------------|
| 1 | [First App & Fragments](lab01-first-app-and-fragments/) | Passing data between activities with intents, and a headlines/article reader built with fragments that adapts to orientation |
| 2 | [Sensors](lab02-sensors/) | Live gravity and magnetic field readings with `SensorManager` |
| 3 | [Activity Recognition](lab03-activity-recognition/) | Detects walking, running, driving and more with Google Play Services, plus device orientation |
| 4 | [Google Maps & Location](lab04-google-maps-location/) | A Google Map that tracks the user's live location with the Fused Location Provider |
| 5 | [Face Detection](lab05-face-detection/) | Detects and boxes faces in camera, gallery or sample photos with ML Kit |
| 6 | [Voice LLM Assistant](lab06-voice-llm-assistant/) | Speech-to-text questions answered by an LLM through a REST API |
| 7 | [Wi-Fi QR Code](lab07-qr-code-wifi/) | Generates Wi-Fi QR codes with ZXing and scans them with ML Kit; extra-credit copy button and Material restyle |

## Skills learned

- **Android fundamentals:** activities, explicit intents, the activity lifecycle, XML layouts, resource qualifiers (`layout-land`)
- **Fragments:** `FragmentManager` transactions, the back stack, fragment-to-activity callbacks, saving state
- **Device hardware:** the sensor framework, the camera through `FileProvider`, the photo picker, speech recognition
- **Location & maps:** Google Maps SDK, Fused Location Provider, Activity Recognition API
- **Background work:** `IntentService`, `PendingIntent`, broadcasts, background threads
- **On-device ML:** ML Kit face detection and barcode scanning
- **Networking:** HTTP POST to a REST API with `HttpURLConnection`, JSON with `org.json`
- **Permissions:** runtime permission requests for location, physical activity and more
- **UI:** Material Components, cards, view animations, edge-to-edge insets

## Tech stack

- **Language:** Kotlin
- **IDE / build:** Android Studio, Gradle (Kotlin DSL, version catalogs)
- **Android:** AndroidX (AppCompat, Fragment, ConstraintLayout, Activity Result API), Material Components; min SDK 24–26
- **Google:** Play Services Location, Maps SDK for Android, ML Kit (Face Detection, Barcode Scanning)
- **Other:** ZXing Android Embedded, Eden AI (OpenAI-compatible LLM API)

## Running a lab

Open a lab folder (for Lab 1, `part-a-first-app/` or `part-b-fragments/`) in Android Studio with **File → Open**, let Gradle sync, and run it. Labs 4 and 6 need your own API key; their READMEs explain where to put it.
