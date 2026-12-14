package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes.dex */
public final class JB2 implements SensorEventListener {
    public final C1647Pv1 a;
    public final SensorManager b;
    public final Sensor c;
    public final float[] d;
    public final float[] e;
    public float f;
    public float g;
    public boolean h;

    public JB2(Context context, C1647Pv1 c1647Pv1) {
        Object nu1;
        this.a = c1647Pv1;
        Sensor defaultSensor = null;
        try {
            Object systemService = context.getSystemService("sensor");
            nu1 = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        SensorManager sensorManager = (SensorManager) (nu1 instanceof NU1 ? null : nu1);
        this.b = sensorManager;
        if (sensorManager != null && (defaultSensor = sensorManager.getDefaultSensor(15)) == null) {
            defaultSensor = sensorManager.getDefaultSensor(11);
        }
        this.c = defaultSensor;
        this.d = new float[9];
        this.e = new float[3];
        this.f = Float.NaN;
    }

    public final void a() {
        Sensor sensor;
        Object nu1;
        SensorManager sensorManager = this.b;
        if (sensorManager == null || (sensor = this.c) == null || this.h) {
            return;
        }
        try {
            nu1 = Boolean.valueOf(sensorManager.registerListener(this, sensor, 100000));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        this.h = ((Boolean) nu1).booleanValue();
    }

    public final void b() {
        if (this.h) {
            this.h = false;
            try {
                SensorManager sensorManager = this.b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                }
            } catch (Throwable unused) {
            }
            this.f = Float.NaN;
            C1647Pv1 c1647Pv1 = this.a;
            c1647Pv1.a = 0.0f;
            c1647Pv1.b = 0.0f;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Object nu1;
        float[] fArr = sensorEvent.values;
        if (fArr != null && fArr.length >= 3) {
            try {
                SensorManager.getRotationMatrixFromVector(this.d, fArr);
                nu1 = SensorManager.getOrientation(this.d, this.e);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (OU1.a(nu1) == null) {
                float[] fArr2 = this.e;
                float f = fArr2[1];
                float f2 = fArr2[2];
                if (Float.isNaN(this.f)) {
                    this.f = f;
                    this.g = f2;
                } else {
                    float f3 = this.f;
                    this.f = AbstractC6494o8.c(f, f3, 0.02f, f3);
                    float f4 = this.g;
                    this.g = AbstractC6494o8.c(f2, f4, 0.02f, f4);
                }
                float fH = AbstractC9316yf3.h((f2 - this.g) / 0.5f, -1.0f, 1.0f);
                float fH2 = AbstractC9316yf3.h((f - this.f) / 0.5f, -1.0f, 1.0f);
                C1647Pv1 c1647Pv1 = this.a;
                c1647Pv1.a = AbstractC6494o8.c(fH, this.a.a, 0.35f, c1647Pv1.a);
                C1647Pv1 c1647Pv2 = this.a;
                c1647Pv2.b = AbstractC6494o8.c(fH2, this.a.b, 0.35f, c1647Pv2.b);
            }
        }
    }
}
