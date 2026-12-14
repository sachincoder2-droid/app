package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: renamed from: xy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9124xy {
    public final LW1 b;
    public final String c;
    public final HashMap a = new HashMap();
    public C5410k52 d = null;

    public C9124xy(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = new C8856wy(cameraCharacteristics, 11);
        } else {
            this.b = new LW1(cameraCharacteristics, 11);
        }
        this.c = str;
    }

    public final Object a(CameraCharacteristics.Key key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return ((CameraCharacteristics) this.b.P).get(key);
        }
        synchronized (this) {
            try {
                Object obj = this.a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object obj2 = ((CameraCharacteristics) this.b.P).get(key);
                if (obj2 != null) {
                    this.a.put(key, obj2);
                }
                return obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final C5410k52 b() {
        if (this.d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    throw new IllegalArgumentException("StreamConfigurationMap is null!");
                }
                C7131qW2 c7131qW2 = new C7131qW2(this.c, 11);
                C5410k52 c5410k52 = new C5410k52();
                c5410k52.Q = new HashMap();
                c5410k52.R = new HashMap();
                new HashMap();
                c5410k52.O = new RF0(streamConfigurationMap, 12);
                c5410k52.P = c7131qW2;
                this.d = c5410k52;
            } catch (AssertionError e) {
                throw new IllegalArgumentException(e.getMessage());
            }
        }
        return this.d;
    }
}
