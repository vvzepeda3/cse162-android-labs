# Lab 7 – Wi-Fi QR Code Generator & Scanner

Generates a Wi-Fi QR code (`WIFI:T:WPA;S:<ssid>;P:<password>;;`) and then scans it to read the network name and password back out.

- **Generate QR Code:** encodes the Wi-Fi credentials into a QR bitmap with ZXing.
- **Scan QR Code:** decodes that bitmap with ML Kit Barcode Scanning and shows the SSID and password (or the plain text, for non-Wi-Fi QR codes).

The SSID and password are demo values (`DemoNetwork` / `demo-password-123`) set at the top of `MainActivity.kt`.

## Extra credit
- **Copy Password button:** after a successful Wi-Fi scan, a button appears that copies the password to the clipboard with `ClipboardManager` / `ClipData` and shows a confirmation `Toast`.
- **Navy/gold Material restyle:** a custom navy (`#002856`) and gold (`#F1B521`) color scheme, rounded Material buttons, the QR code and result in elevated `MaterialCardView`s, and a 500 ms **fade-in animation** when a new QR code appears.

## Key concepts
- QR generation with ZXing `BarcodeEncoder` and `BarcodeFormat.QR_CODE`
- ML Kit `BarcodeScanning` with `BarcodeScannerOptions` (QR only), and reading the `Barcode.TYPE_WIFI` fields
- `ClipboardManager` for copy to clipboard
- View property animation (`animate().alpha()`)
- Material Components (`MaterialCardView`, corner radius, elevation), edge-to-edge insets, `ScrollView` layout

## Libraries
- ZXing Android Embedded (`com.journeyapps:zxing-android-embedded`)
- Google ML Kit Barcode Scanning (`com.google.mlkit:barcode-scanning`)
- AndroidX AppCompat, ConstraintLayout, Material Components

## How to run
1. Open this folder in Android Studio and let Gradle sync.
2. Run it on a device or an emulator.
3. Tap **Generate QR Code**, then **Scan QR Code**, then **Copy Password**.

![screenshot](screenshot.png)
