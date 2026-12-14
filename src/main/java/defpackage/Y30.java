package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y30 {
    public static W30 a(C9124xy c9124xy) {
        Long l = (Long) c9124xy.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
        if (l != null) {
            return X30.b(l.longValue());
        }
        return null;
    }
}
