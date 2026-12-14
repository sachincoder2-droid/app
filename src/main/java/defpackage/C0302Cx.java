package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Cx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0302Cx extends CameraDevice.StateCallback {
    public final Executor a;
    public final ScheduledExecutorService b;
    public RunnableC0198Bx c;
    public ScheduledFuture d;
    public final C1704Qj2 e = new C1704Qj2(this);
    public final /* synthetic */ C0406Dx f;

    public C0302Cx(C0406Dx c0406Dx, ExecutorC3804e52 executorC3804e52, ScheduledExecutorServiceC8017tp0 scheduledExecutorServiceC8017tp0) {
        this.f = c0406Dx;
        this.a = executorC3804e52;
        this.b = scheduledExecutorServiceC8017tp0;
    }

    public final boolean a() {
        if (this.d == null) {
            return false;
        }
        Objects.toString(this.c);
        this.f.toString();
        this.c.P = true;
        this.c = null;
        this.d.cancel(false);
        this.d = null;
        return true;
    }

    public final void b() {
        Re3.f(null, this.c == null);
        Re3.f(null, this.d == null);
        C1704Qj2 c1704Qj2 = this.e;
        c1704Qj2.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (c1704Qj2.O == -1) {
            c1704Qj2.O = jUptimeMillis;
        }
        long j = jUptimeMillis - c1704Qj2.O;
        C0302Cx c0302Cx = (C0302Cx) c1704Qj2.P;
        long j2 = !c0302Cx.c() ? ModuleDescriptor.MODULE_VERSION : 1800000;
        C0406Dx c0406Dx = this.f;
        if (j >= j2) {
            c1704Qj2.O = -1L;
            c0302Cx.c();
            c0406Dx.D(2, null, false);
        } else {
            this.c = new RunnableC0198Bx(this, this.a);
            c1704Qj2.c();
            Objects.toString(this.c);
            boolean z = c0406Dx.k0;
            c0406Dx.toString();
            this.d = this.b.schedule(this.c, c1704Qj2.c(), TimeUnit.MILLISECONDS);
        }
    }

    public final boolean c() {
        int i;
        C0406Dx c0406Dx = this.f;
        return c0406Dx.k0 && ((i = c0406Dx.X) == 1 || i == 2);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f.toString();
        Re3.f("Unexpected onClose callback on camera device: " + cameraDevice, this.f.W == null);
        int iC = AbstractC0094Ax.C(this.f.n0);
        if (iC != 5) {
            if (iC == 6) {
                C0406Dx c0406Dx = this.f;
                int i = c0406Dx.X;
                if (i == 0) {
                    c0406Dx.H(false);
                    return;
                }
                "Camera closed due to error: ".concat(C0406Dx.s(i));
                c0406Dx.toString();
                b();
                return;
            }
            if (iC != 7) {
                throw new IllegalStateException("Camera closed while in state: ".concat(AbstractC1329Mu.p(this.f.n0)));
            }
        }
        Re3.f(null, this.f.v());
        this.f.r();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f.toString();
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        C0406Dx c0406Dx = this.f;
        c0406Dx.W = cameraDevice;
        c0406Dx.X = i;
        switch (AbstractC0094Ax.C(c0406Dx.n0)) {
            case 2:
            case 3:
            case 4:
            case 6:
                cameraDevice.getId();
                AbstractC1329Mu.m(this.f.n0);
                int i2 = 3;
                Re3.f("Attempt to handle open error from non open state: ".concat(AbstractC1329Mu.p(this.f.n0)), this.f.n0 == 3 || this.f.n0 == 4 || this.f.n0 == 5 || this.f.n0 == 7);
                if (i != 1 && i != 2 && i != 4) {
                    cameraDevice.getId();
                    this.f.D(6, new C9340yl(i != 3 ? 6 : 5, null), true);
                    this.f.p();
                    return;
                }
                cameraDevice.getId();
                C0406Dx c0406Dx2 = this.f;
                Re3.f("Can only reopen camera device after error if the camera device is actually in an error state.", c0406Dx2.X != 0);
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2) {
                    i2 = 1;
                }
                c0406Dx2.D(7, new C9340yl(i2, null), true);
                c0406Dx2.p();
                return;
            case 5:
            case 7:
                cameraDevice.getId();
                AbstractC1329Mu.m(this.f.n0);
                this.f.p();
                return;
            default:
                throw new IllegalStateException("onError() should not be possible from state: ".concat(AbstractC1329Mu.p(this.f.n0)));
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f.toString();
        C0406Dx c0406Dx = this.f;
        c0406Dx.W = cameraDevice;
        c0406Dx.X = 0;
        this.e.O = -1L;
        int iC = AbstractC0094Ax.C(c0406Dx.n0);
        if (iC != 2) {
            if (iC != 5) {
                if (iC != 6) {
                    if (iC != 7) {
                        throw new IllegalStateException("onOpened() should not be possible from state: ".concat(AbstractC1329Mu.p(this.f.n0)));
                    }
                }
            }
            Re3.f(null, this.f.v());
            this.f.W.close();
            this.f.W = null;
            return;
        }
        this.f.C(4);
        C8324uz c8324uz = this.f.c0;
        String id = cameraDevice.getId();
        C0406Dx c0406Dx2 = this.f;
        if (c8324uz.d(id, c0406Dx2.b0.c(c0406Dx2.W.getId()))) {
            this.f.y();
        }
    }
}
