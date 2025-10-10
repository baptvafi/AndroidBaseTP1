package com.example.tp1;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;

import androidx.annotation.Nullable;

public class Accelerometre extends View {

    Sensor accelerometre;
    float pencheH;
    float pencheV;
    float penche;


    public Accelerometre(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        Log.i("sensor_p", "start sensor");
        SensorManager m = (SensorManager) context.getSystemService
                (Context.SENSOR_SERVICE);
        accelerometre = m.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        m.registerListener(mSensorEventListener, accelerometre,SensorManager.SENSOR_DELAY_UI);
    }

    final SensorEventListener mSensorEventListener = new
            SensorEventListener() {
                public void onAccuracyChanged(Sensor sensor, int accuracy) {
                }
                public void onSensorChanged(SensorEvent sensorEvent) {
                // Que faire en cas d'évènements sur le capteur ?
                    pencheH = -(int)(sensorEvent.values[0]);
                    pencheV = (int)(sensorEvent.values[1]);
                    penche = pencheH*pencheH+pencheV*pencheV;
                    Log.i("sensor_p", ""+penche);
                }
            };
}
