package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: renamed from: mA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5968mA extends AbstractC4839hy {
    public final CameraCaptureSession.CaptureCallback a;

    public C5968mA(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.a = captureCallback;
    }
}
