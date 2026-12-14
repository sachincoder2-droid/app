package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: renamed from: qy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7249qy implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7516ry P;
    public final /* synthetic */ CameraCaptureSession Q;

    public /* synthetic */ RunnableC7249qy(C7516ry c7516ry, CameraCaptureSession cameraCaptureSession, int i) {
        this.O = i;
        this.P = c7516ry;
        this.Q = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.a.onActive(this.Q);
                break;
            case 1:
                this.P.a.onClosed(this.Q);
                break;
            case 2:
                AbstractC8235ue.b(this.P.a, this.Q);
                break;
            case 3:
                this.P.a.onConfigured(this.Q);
                break;
            case 4:
                this.P.a.onReady(this.Q);
                break;
            default:
                this.P.a.onConfigureFailed(this.Q);
                break;
        }
    }
}
