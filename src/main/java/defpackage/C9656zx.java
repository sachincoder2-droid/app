package defpackage;

import android.hardware.camera2.CameraManager;

/* JADX INFO: renamed from: zx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9656zx extends CameraManager.AvailabilityCallback implements InterfaceC8056tz {
    public final String a;
    public boolean b = true;
    public final /* synthetic */ C0406Dx c;

    public C9656zx(C0406Dx c0406Dx, String str) {
        this.c = c0406Dx;
        this.a = str;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.a.equals(str)) {
            this.b = true;
            if (this.c.n0 == 2) {
                this.c.H(false);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (this.a.equals(str)) {
            this.b = false;
        }
    }
}
