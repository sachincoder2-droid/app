package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: ar2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2940ar2 extends C2668Zq2 {
    public final Object o;
    public List p;
    public C2010Ti0 q;
    public final C2314Wg0 r;
    public final VP2 s;
    public final C8289uq0 t;

    public C2940ar2(KA ka, KA ka2, C4561gv1 c4561gv1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c4561gv1, executor, scheduledExecutorService, handler);
        this.o = new Object();
        this.r = new C2314Wg0(ka, ka2);
        this.s = new VP2(ka);
        C8289uq0 c8289uq0 = new C8289uq0();
        this.t = c8289uq0;
    }

    @Override // defpackage.C2668Zq2, defpackage.AbstractC2356Wq2
    public final void c(C2668Zq2 c2668Zq2) {
        synchronized (this.o) {
            C2314Wg0 c2314Wg0 = this.r;
            List list = this.p;
            if ((c2314Wg0.a || c2314Wg0.b || c2314Wg0.c) && list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((SX) it.next()).a();
                }
            }
        }
        super.c(c2668Zq2);
    }

    @Override // defpackage.C2668Zq2, defpackage.AbstractC2356Wq2
    public final void e(C2668Zq2 c2668Zq2) {
        C4561gv1 c4561gv1 = this.b;
        synchronized (c4561gv1.b) {
            new ArrayList((LinkedHashSet) c4561gv1.e);
        }
        synchronized (c4561gv1.b) {
            new ArrayList((LinkedHashSet) c4561gv1.c);
        }
        C8289uq0 c8289uq0 = this.t;
        c8289uq0.getClass();
        super.e(c2668Zq2);
        c8289uq0.getClass();
    }

    @Override // defpackage.C2668Zq2
    public final void i() {
        VP2 vp2 = this.s;
        synchronized (vp2.b) {
            try {
                if (vp2.a && !vp2.e) {
                    vp2.c.cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Z03.h(this.s.c).a(new RunnableC1963Sw1(this, 14), this.d);
    }

    @Override // defpackage.C2668Zq2
    public final InterfaceFutureC7364rO0 k() {
        return Z03.h(this.s.c);
    }

    @Override // defpackage.C2668Zq2
    public final InterfaceFutureC7364rO0 l(CameraDevice cameraDevice, C7821t52 c7821t52, List list) {
        ArrayList arrayList;
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0H;
        synchronized (this.o) {
            VP2 vp2 = this.s;
            C4561gv1 c4561gv1 = this.b;
            synchronized (c4561gv1.b) {
                arrayList = new ArrayList((LinkedHashSet) c4561gv1.d);
            }
            C8019tp2 c8019tp2 = new C8019tp2(this, 3);
            vp2.getClass();
            C2010Ti0 c2010Ti0A = VP2.a(cameraDevice, c7821t52, list, arrayList, c8019tp2);
            this.q = c2010Ti0A;
            interfaceFutureC7364rO0H = Z03.h(c2010Ti0A);
        }
        return interfaceFutureC7364rO0H;
    }

    @Override // defpackage.C2668Zq2
    public final int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        int iN;
        VP2 vp2 = this.s;
        synchronized (vp2.b) {
            try {
                if (vp2.a) {
                    C0718Gx c0718Gx = new C0718Gx(Arrays.asList(vp2.f, captureCallback));
                    vp2.e = true;
                    captureCallback = c0718Gx;
                }
                iN = super.n(captureRequest, captureCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iN;
    }

    @Override // defpackage.C2668Zq2
    public final InterfaceFutureC7364rO0 o(ArrayList arrayList) {
        InterfaceFutureC7364rO0 interfaceFutureC7364rO0O;
        synchronized (this.o) {
            this.p = arrayList;
            interfaceFutureC7364rO0O = super.o(arrayList);
        }
        return interfaceFutureC7364rO0O;
    }

    @Override // defpackage.C2668Zq2
    public final boolean p() {
        boolean z;
        boolean zP;
        synchronized (this.o) {
            try {
                synchronized (this.a) {
                    z = this.h != null;
                }
                if (z) {
                    C2314Wg0 c2314Wg0 = this.r;
                    List list = this.p;
                    if ((c2314Wg0.a || c2314Wg0.b || c2314Wg0.c) && list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((SX) it.next()).a();
                        }
                    }
                } else {
                    C2010Ti0 c2010Ti0 = this.q;
                    if (c2010Ti0 != null) {
                        c2010Ti0.cancel(true);
                    }
                }
                zP = super.p();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zP;
    }
}
