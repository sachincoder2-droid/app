package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: renamed from: Gy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0722Gy extends C0618Fy {
    @Override // defpackage.C0618Fy
    public final void d(C7821t52 c7821t52) throws C4571gy {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) c7821t52.a.a();
        sessionConfiguration.getClass();
        try {
            ((CameraDevice) this.a).createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e) {
            throw new C4571gy(e);
        }
    }
}
