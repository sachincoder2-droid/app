package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: Zq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2668Zq2 extends AbstractC2356Wq2 {
    public final C4561gv1 b;
    public final Handler c;
    public final Executor d;
    public final ScheduledExecutorService e;
    public AbstractC2356Wq2 f;
    public LS1 g;
    public C4031ex h;
    public C3229bx i;
    public C2010Ti0 j;
    public final Object a = new Object();
    public List k = null;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    public C2668Zq2(C4561gv1 c4561gv1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.b = c4561gv1;
        this.c = handler;
        this.d = executor;
        this.e = scheduledExecutorService;
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void a(C2668Zq2 c2668Zq2) {
        Objects.requireNonNull(this.f);
        this.f.a(c2668Zq2);
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void b(C2668Zq2 c2668Zq2) {
        Objects.requireNonNull(this.f);
        this.f.b(c2668Zq2);
    }

    @Override // defpackage.AbstractC2356Wq2
    public void c(C2668Zq2 c2668Zq2) {
        C4031ex c4031ex;
        synchronized (this.a) {
            try {
                if (this.l) {
                    c4031ex = null;
                } else {
                    this.l = true;
                    Re3.e(this.h, "Need to call openCaptureSession before using this API.");
                    c4031ex = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m();
        if (c4031ex != null) {
            c4031ex.P.a(new RunnableC2460Xq2(this, c2668Zq2, 0), AbstractC3162bg3.b());
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void d(C2668Zq2 c2668Zq2) {
        C2668Zq2 c2668Zq3;
        Objects.requireNonNull(this.f);
        m();
        C4561gv1 c4561gv1 = this.b;
        Iterator it = c4561gv1.m().iterator();
        while (it.hasNext() && (c2668Zq3 = (C2668Zq2) it.next()) != this) {
            c2668Zq3.m();
        }
        synchronized (c4561gv1.b) {
            ((LinkedHashSet) c4561gv1.e).remove(this);
        }
        this.f.d(c2668Zq2);
    }

    @Override // defpackage.AbstractC2356Wq2
    public void e(C2668Zq2 c2668Zq2) {
        C2668Zq2 c2668Zq3;
        Objects.requireNonNull(this.f);
        C4561gv1 c4561gv1 = this.b;
        synchronized (c4561gv1.b) {
            ((LinkedHashSet) c4561gv1.c).add(this);
            ((LinkedHashSet) c4561gv1.e).remove(this);
        }
        Iterator it = c4561gv1.m().iterator();
        while (it.hasNext() && (c2668Zq3 = (C2668Zq2) it.next()) != this) {
            c2668Zq3.m();
        }
        this.f.e(c2668Zq2);
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void f(C2668Zq2 c2668Zq2) {
        Objects.requireNonNull(this.f);
        this.f.f(c2668Zq2);
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void g(C2668Zq2 c2668Zq2) {
        C4031ex c4031ex;
        synchronized (this.a) {
            try {
                if (this.n) {
                    c4031ex = null;
                } else {
                    this.n = true;
                    Re3.e(this.h, "Need to call openCaptureSession before using this API.");
                    c4031ex = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c4031ex != null) {
            c4031ex.P.a(new RunnableC2460Xq2(this, c2668Zq2, 1), AbstractC3162bg3.b());
        }
    }

    @Override // defpackage.AbstractC2356Wq2
    public final void h(C2668Zq2 c2668Zq2, Surface surface) {
        Objects.requireNonNull(this.f);
        this.f.h(c2668Zq2, surface);
    }

    public void i() {
        Re3.e(this.g, "Need to call openCaptureSession before using this API.");
        C4561gv1 c4561gv1 = this.b;
        synchronized (c4561gv1.b) {
            ((LinkedHashSet) c4561gv1.d).add(this);
        }
        ((CameraCaptureSession) ((RA0) this.g.O).P).close();
        this.d.execute(new RunnableC1963Sw1(this, 13));
    }

    public final void j(CameraCaptureSession cameraCaptureSession) {
        if (this.g == null) {
            Handler handler = this.c;
            LS1 ls1 = new LS1();
            if (Build.VERSION.SDK_INT >= 28) {
                ls1.O = new C7784sy(cameraCaptureSession, null);
            } else {
                ls1.O = new RA0(cameraCaptureSession, new C8052ty(handler));
            }
            this.g = ls1;
        }
    }

    public InterfaceFutureC7364rO0 k() {
        return C0831Hz0.Q;
    }

    public InterfaceFutureC7364rO0 l(CameraDevice cameraDevice, C7821t52 c7821t52, List list) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new C0831Hz0(new CancellationException("Opener is disabled"), 1);
                }
                C4561gv1 c4561gv1 = this.b;
                synchronized (c4561gv1.b) {
                    ((LinkedHashSet) c4561gv1.e).add(this);
                }
                Handler handler = this.c;
                LS1 ls1 = new LS1();
                if (Build.VERSION.SDK_INT >= 28) {
                    cameraDevice.getClass();
                    ls1.O = new C0722Gy(cameraDevice, null);
                } else {
                    ls1.O = new C0618Fy(cameraDevice, new C0826Hy(handler));
                }
                C4031ex c4031exI = Kf3.i(new C2564Yq2(this, list, ls1, c7821t52));
                this.h = c4031exI;
                Z03.a(c4031exI, new RF0(this, 14), AbstractC3162bg3.b());
                return Z03.h(this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        synchronized (this.a) {
            try {
                List list = this.k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((SX) it.next()).b();
                    }
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        Re3.e(this.g, "Need to call openCaptureSession before using this API.");
        return ((RA0) this.g.O).s(captureRequest, this.d, captureCallback);
    }

    public InterfaceFutureC7364rO0 o(ArrayList arrayList) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new C0831Hz0(new CancellationException("Opener is disabled"), 1);
                }
                Executor executor = this.d;
                ScheduledExecutorService scheduledExecutorService = this.e;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Z03.h(((SX) it.next()).c()));
                }
                C2010Ti0 c2010Ti0B = C2010Ti0.b(Kf3.i(new TX(arrayList2, scheduledExecutorService, executor)));
                C1445Nx c1445Nx = new C1445Nx(12, this, arrayList);
                Executor executor2 = this.d;
                c2010Ti0B.getClass();
                RunnableC6784pD runnableC6784pDN = Z03.n(c2010Ti0B, c1445Nx, executor2);
                this.j = runnableC6784pDN;
                return Z03.h(runnableC6784pDN);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        boolean z;
        boolean z2;
        C2010Ti0 c2010Ti0 = null;
        try {
            synchronized (this.a) {
                try {
                    if (!this.m) {
                        C2010Ti0 c2010Ti1 = this.j;
                        c2010Ti0 = c2010Ti1 != null ? c2010Ti1 : null;
                        this.m = true;
                    }
                    synchronized (this.a) {
                        z = this.h != null;
                    }
                    z2 = !z;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (c2010Ti0 != null) {
                c2010Ti0.cancel(true);
            }
            return z2;
        } catch (Throwable th2) {
            if (c2010Ti0 != null) {
                c2010Ti0.cancel(true);
            }
            throw th2;
        }
    }

    public final LS1 q() {
        this.g.getClass();
        return this.g;
    }
}
