package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: nz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C6449nz extends C6181mz {
    @Override // defpackage.C6181mz, defpackage.YJ1
    public final CameraCharacteristics j(String str) throws C4571gy {
        try {
            return ((CameraManager) this.P).getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw C4571gy.a(e);
        }
    }

    @Override // defpackage.C6181mz, defpackage.YJ1
    public final void s(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C4571gy {
        try {
            ((CameraManager) this.P).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw C4571gy.a(e);
        }
    }
}
