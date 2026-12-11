package com.example.victoria_zepedacse162_lab_2sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class MainActivity : AppCompatActivity(), SensorEventListener {
    private lateinit var sensorManager: SensorManager
    private var gravity: Sensor? = null
    private var magnetic: Sensor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        gravity = sensorManager.getDefaultSensor(Sensor.TYPE_GRAVITY)
        magnetic = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)
    }

    override fun onResume() {
        super.onResume()
        sensorManager.registerListener(this, gravity, SensorManager.SENSOR_DELAY_NORMAL)
        sensorManager.registerListener(this, magnetic, SensorManager.SENSOR_DELAY_NORMAL)
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(sensorEvent: SensorEvent) {
        val df = DecimalFormat("0.00")

        if (sensorEvent.sensor.type == Sensor.TYPE_GRAVITY) {
            val xgrav = sensorEvent.values[0]
            val ygrav = sensorEvent.values[1]
            val zgrav = sensorEvent.values[2]

            val gravX = findViewById<EditText>(R.id.gravValue_x)
            gravX.setText(df.format(xgrav) + " m/s\u00B2")

            val gravY = findViewById<EditText>(R.id.gravValue_y)
            gravY.setText(df.format(ygrav) + " m/s\u00B2")

            val gravZ = findViewById<EditText>(R.id.gravValue_z)
            gravZ.setText(df.format(zgrav) + " m/s\u00B2")
        }

        if (sensorEvent.sensor.type == Sensor.TYPE_MAGNETIC_FIELD) {
            val xmag = sensorEvent.values[0]
            val ymag = sensorEvent.values[1]
            val zmag = sensorEvent.values[2]

            val magX = findViewById<EditText>(R.id.magValue_x)
            magX.setText(df.format(xmag) + "\u00B5T")

            val magY = findViewById<EditText>(R.id.magValue_y)
            magY.setText(df.format(ymag) + "\u00B5T")

            val magZ = findViewById<EditText>(R.id.magValue_z)
            magZ.setText(df.format(zmag) + "\u00B5T")
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // usually can leave this empty
    }
}