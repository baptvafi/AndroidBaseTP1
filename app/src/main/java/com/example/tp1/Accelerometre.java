package com.example.tp1;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class Accelerometre extends View {

    Sensor accelerometre;

    public Accelerometre(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        SensorManager m = (SensorManager) context.getSystemService
                (Context.SENSOR_SERVICE);
        accelerometre = m.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
    }

    final SensorEventListener mSensorEventListener = new
            SensorEventListener() {
                public void onAccuracyChanged(Sensor sensor, int accuracy) {
                }
                public void onSensorChanged(SensorEvent sensorEvent) {
                // Que faire en cas d'évènements sur le capteur ?
                    terrain.pencheH = -(int)(sensorEvent.values[0]);
                    terrain.pencheV = (int)(sensorEvent.values[1]);
                    terrain.penche =
                            terrain.pencheH*terrain.pencheH+terrain.pencheV*terrain.
                                    pencheV;
                }
            };
            m.registerListener(mSensorEventListener, accelerometre,
            SensorManager.SENSOR_DELAY_UI);
}
