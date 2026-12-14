package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: sy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7784sy extends RA0 {
    @Override // defpackage.RA0
    public final int l(ArrayList arrayList, Executor executor, C7780sx c7780sx) {
        return ((CameraCaptureSession) this.P).captureBurstRequests(arrayList, executor, c7780sx);
    }

    @Override // defpackage.RA0
    public final int s(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.P).setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
