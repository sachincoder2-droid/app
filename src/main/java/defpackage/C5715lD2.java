package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: renamed from: lD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5715lD2 implements SensorEventListener {
    public final /* synthetic */ C6787pD2 a;

    public C5715lD2(C6787pD2 c6787pD2) {
        this.a = c6787pD2;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr.length < 3) {
            return;
        }
        Float fValueOf = Float.valueOf(fArr[0]);
        Float fValueOf2 = Float.valueOf(sensorEvent.values[1]);
        Float fValueOf3 = Float.valueOf(sensorEvent.values[2]);
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = fValueOf2.floatValue();
        float fFloatValue3 = fValueOf3.floatValue();
        float fSqrt = (float) Math.sqrt((fFloatValue3 * fFloatValue3) + (fFloatValue2 * fFloatValue2) + (fFloatValue * fFloatValue));
        C8930xD2 c8930xD2 = C8930xD2.a;
        if (Math.abs(fSqrt - 9.81f) < this.a.e().e().P) {
            this.a.f = 0;
            return;
        }
        this.a.f++;
        if (this.a.f >= 2) {
            this.a.f = 0;
            this.a.d(EnumC8662wD2.MOTION);
        }
    }
}
