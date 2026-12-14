package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: mz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C6181mz extends YJ1 {
    public static boolean y(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            return (!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName());
        }
        return false;
    }

    @Override // defpackage.YJ1
    public CameraCharacteristics j(String str) throws C4571gy {
        try {
            return super.j(str);
        } catch (RuntimeException e) {
            if (y(e)) {
                throw new C4571gy(e);
            }
            throw e;
        }
    }

    @Override // defpackage.YJ1
    public void s(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws C4571gy {
        try {
            ((CameraManager) this.P).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw new C4571gy(e);
        } catch (IllegalArgumentException e2) {
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            if (!y(e4)) {
                throw e4;
            }
            throw new C4571gy(e4);
        }
    }

    @Override // defpackage.YJ1
    public final void t(ExecutorC3804e52 executorC3804e52, C9656zx c9656zx) {
        ((CameraManager) this.P).registerAvailabilityCallback(executorC3804e52, c9656zx);
    }

    @Override // defpackage.YJ1
    public final void x(CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.P).unregisterAvailabilityCallback(availabilityCallback);
    }
}
