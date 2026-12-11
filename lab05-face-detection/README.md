# Lab 5 – Face Detection

Detects faces in a photo with Google ML Kit and draws a red box around each one, along with the number of faces found. A photo can come from:
- **Take Photo**: the camera app (full-size image through a `FileProvider`)
- **Choose Photo**: the system photo picker
- **Test Images**: three bundled sample photos with 1, 6 and 10 faces

## Key concepts
- Activity Result API: `ActivityResultContracts.TakePicture` and `PickVisualMedia`
- Sharing a file URI with the camera app via `FileProvider`
- Decoding and downsampling bitmaps, and fixing rotation with EXIF data (`ExifInterface` + `Matrix`)
- ML Kit `FaceDetection` (accurate mode) on an `InputImage`
- Drawing on a bitmap with `Canvas` and `Paint`
- Loading files from `assets/`

## Libraries
- Google ML Kit Face Detection (`com.google.mlkit:face-detection`)
- AndroidX ExifInterface
- AndroidX AppCompat, Activity, ConstraintLayout, Material Components

## How to run
1. Open this folder in Android Studio and let Gradle sync.
2. Run it on a device or an emulator.
3. Tap **Test Images** to try the bundled samples, or take or choose your own photo.

![screenshot](screenshot.png)
