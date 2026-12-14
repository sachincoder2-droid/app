package defpackage;

import android.hardware.camera2.CaptureRequest;

/* JADX INFO: renamed from: Fw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0611Fw0 extends C0926Ix {
    public static final C0611Fw0 c = new C0611Fw0(new C0715Gw0(0));
    public final C0715Gw0 b;

    public C0611Fw0(C0715Gw0 c0715Gw0) {
        this.b = c0715Gw0;
    }

    @Override // defpackage.C0926Ix
    public final void a(QI2 qi2, C6236nA c6236nA) {
        super.a(qi2, c6236nA);
        if (!(qi2 instanceof C0091Aw0)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        C0091Aw0 c0091Aw0 = (C0091Aw0) qi2;
        C2911ak1 c2911ak1G = C2911ak1.g();
        C0358Dl c0358Dl = C0091Aw0.P;
        if (c0091Aw0.a(c0358Dl)) {
            int iIntValue = ((Integer) c0091Aw0.h(c0358Dl)).intValue();
            this.b.getClass();
            if (((C0819Hw0) DZ.a.d(C0819Hw0.class)) != null) {
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    c2911ak1G.p(C3500cy.N(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    c2911ak1G.p(C3500cy.N(key2), Boolean.FALSE);
                }
            }
        }
        c6236nA.c(new C3500cy(C7239qv1.e(c2911ak1G), 14));
    }
}
