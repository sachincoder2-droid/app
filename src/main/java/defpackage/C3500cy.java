package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: cy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3500cy extends LW1 {
    public static final C0358Dl V = new C0358Dl(null, "camera2.captureRequest.templateType", Integer.TYPE);
    public static final C0358Dl W = new C0358Dl(null, "camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final C0358Dl X = new C0358Dl(null, "camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final C0358Dl Y = new C0358Dl(null, "camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final C0358Dl Z = new C0358Dl(null, "camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final C0358Dl a0 = new C0358Dl(null, "camera2.cameraEvent.callback", C1138Ky.class);
    public static final C0358Dl b0 = new C0358Dl(null, "camera2.captureRequest.tag", Object.class);
    public static final C0358Dl c0 = new C0358Dl(null, "camera2.cameraCaptureSession.physicalCameraId", String.class);

    public static C0358Dl N(CaptureRequest.Key key) {
        return new C0358Dl(key, "camera2.captureRequest.option." + key.getName(), Object.class);
    }
}
