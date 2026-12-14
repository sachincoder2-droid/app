package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import java.util.ArrayList;

/* JADX INFO: renamed from: m52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5946m52 extends AbstractC5678l52 {
    public static C5946m52 e(QI2 qi2, Size size) {
        int i = 14;
        if (((C3767dy) qi2.d(QI2.F, null)) == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) qi2.d(InterfaceC1960Sv2.A, qi2.toString())));
        }
        C5946m52 c5946m52 = new C5946m52();
        C6750p52 c6750p52 = (C6750p52) qi2.d(QI2.D, null);
        LQ lq = C7239qv1.Q;
        int i2 = C6750p52.a().f.c;
        ArrayList arrayList = c5946m52.d;
        ArrayList arrayList2 = c5946m52.c;
        C6236nA c6236nA = c5946m52.b;
        if (c6750p52 != null) {
            C6504oA c6504oA = c6750p52.f;
            i2 = c6504oA.c;
            for (CameraDevice.StateCallback stateCallback : c6750p52.b) {
                if (!arrayList2.contains(stateCallback)) {
                    arrayList2.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : c6750p52.c) {
                if (!arrayList.contains(stateCallback2)) {
                    arrayList.add(stateCallback2);
                }
            }
            c6236nA.a(c6504oA.e);
            lq = c6504oA.b;
        }
        c6236nA.getClass();
        c6236nA.b = C2911ak1.i(lq);
        if (qi2 instanceof IK1) {
            Rational rational = LK1.a;
            if (((MK1) DZ.a.d(MK1.class)) != null) {
                if (!LK1.a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                    C2911ak1 c2911ak1G = C2911ak1.g();
                    c2911ak1G.p(C3500cy.N(CaptureRequest.TONEMAP_MODE), 2);
                    c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), i));
                }
            }
        }
        c6236nA.c = ((Integer) qi2.d(C3500cy.V, Integer.valueOf(i2))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) qi2.d(C3500cy.X, new C1034Jy());
        if (!arrayList2.contains(stateCallback3)) {
            arrayList2.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) qi2.d(C3500cy.Y, new C8588vy());
        if (!arrayList.contains(stateCallback4)) {
            arrayList.add(stateCallback4);
        }
        C5968mA c5968mA = new C5968mA((CameraCaptureSession.CaptureCallback) qi2.d(C3500cy.Z, new C0822Hx()));
        c6236nA.b(c5968mA);
        ArrayList arrayList3 = c5946m52.f;
        if (!arrayList3.contains(c5968mA)) {
            arrayList3.add(c5968mA);
        }
        C2911ak1 c2911ak1G2 = C2911ak1.g();
        C0358Dl c0358Dl = C3500cy.a0;
        c2911ak1G2.p(c0358Dl, (C1138Ky) qi2.d(c0358Dl, C1138Ky.a()));
        C0358Dl c0358Dl2 = C3500cy.c0;
        c2911ak1G2.p(c0358Dl2, (String) qi2.d(c0358Dl2, null));
        C0358Dl c0358Dl3 = C3500cy.W;
        Long l = (Long) qi2.d(c0358Dl3, -1L);
        l.getClass();
        c2911ak1G2.p(c0358Dl3, l);
        c6236nA.c(c2911ak1G2);
        c6236nA.c(new LW1(C7239qv1.e(C7575sA.d(qi2).b), i));
        return c5946m52;
    }

    public final void a(InterfaceC6214n52 interfaceC6214n52) {
        this.e.add(interfaceC6214n52);
    }

    public final void b(LQ lq) {
        this.b.c(lq);
    }

    public final void c(SX sx, W30 w30) {
        C8890x5 c8890x5A = C7468rm.a(sx);
        if (w30 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        c8890x5A.f = w30;
        this.a.add(c8890x5A.n());
        this.b.a.add(sx);
    }

    public final C6750p52 d() {
        return new C6750p52(new ArrayList(this.a), new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.f), new ArrayList(this.e), this.b.d(), this.g);
    }
}
