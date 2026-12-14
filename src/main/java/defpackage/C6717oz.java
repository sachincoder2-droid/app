package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Set;

/* JADX INFO: renamed from: oz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6717oz extends C6449nz {
    @Override // defpackage.YJ1
    public final Set k() throws C4571gy {
        try {
            return ((CameraManager) this.P).getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw C4571gy.a(e);
        }
    }
}
