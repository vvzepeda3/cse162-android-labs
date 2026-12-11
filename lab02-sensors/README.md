# Lab 2 – Sensors

Shows live readings from the device's **gravity** sensor (m/s²) and **magnetic field** sensor (µT) on the X, Y and Z axes.

## Key concepts
- `SensorManager`, `Sensor.TYPE_GRAVITY` and `Sensor.TYPE_MAGNETIC_FIELD`
- Implementing `SensorEventListener` (`onSensorChanged`, `onAccuracyChanged`)
- Registering in `onResume` and unregistering in `onPause` to save battery
- Formatting values with `DecimalFormat`

## Libraries
AndroidX AppCompat, ConstraintLayout, Material Components (no third-party libraries; uses the Android sensor framework)

## How to run
1. Open this folder in Android Studio and let Gradle sync.
2. Run it on a physical device for real readings. On the emulator, use **Extended Controls → Virtual sensors** to move the device.

![screenshot](screenshot.png)
