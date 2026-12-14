package defpackage;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: renamed from: Dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0410Dy implements Runnable {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0514Ey P;
    public final /* synthetic */ CameraDevice Q;

    public /* synthetic */ RunnableC0410Dy(C0514Ey c0514Ey, CameraDevice cameraDevice, int i) {
        this.O = i;
        this.P = c0514Ey;
        this.Q = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                this.P.a.onClosed(this.Q);
                break;
            case 1:
                this.P.a.onDisconnected(this.Q);
                break;
            default:
                this.P.a.onOpened(this.Q);
                break;
        }
    }
}
