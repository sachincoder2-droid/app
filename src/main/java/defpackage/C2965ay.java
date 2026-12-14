package defpackage;

import android.hardware.camera2.CaptureRequest;
import java.util.UUID;

/* JADX INFO: renamed from: ay, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2965ay implements P80, PI2 {
    public final /* synthetic */ int a;
    public final C2911ak1 b;

    public C2965ay(C2911ak1 c2911ak1) {
        Object objH;
        this.a = 2;
        this.b = c2911ak1;
        Object objH2 = null;
        try {
            objH = c2911ak1.h(InterfaceC1960Sv2.B);
        } catch (IllegalArgumentException unused) {
            objH = null;
        }
        Class cls = (Class) objH;
        if (cls != null && !cls.equals(C4530gn2.class)) {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
        C0358Dl c0358Dl = InterfaceC1960Sv2.B;
        C2911ak1 c2911ak2 = this.b;
        c2911ak2.p(c0358Dl, C4530gn2.class);
        try {
            objH2 = c2911ak2.h(InterfaceC1960Sv2.A);
        } catch (IllegalArgumentException unused2) {
        }
        if (objH2 == null) {
            c2911ak2.p(InterfaceC1960Sv2.A, C4530gn2.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    @Override // defpackage.P80
    public InterfaceC1080Kj1 a() {
        switch (this.a) {
            case 0:
                throw null;
            default:
                return this.b;
        }
    }

    @Override // defpackage.PI2
    public QI2 b() {
        return new C4798hn2(C7239qv1.e(this.b));
    }

    public void c(CaptureRequest.Key key, Object obj) {
        this.b.p(C3500cy.N(key), obj);
    }

    public C2965ay(int i) {
        Object objH;
        this.a = i;
        switch (i) {
            case 1:
                C2911ak1 c2911ak1G = C2911ak1.g();
                this.b = c2911ak1G;
                Object objH2 = null;
                try {
                    objH = c2911ak1G.h(InterfaceC1960Sv2.B);
                    break;
                } catch (IllegalArgumentException unused) {
                    objH = null;
                }
                Class cls = (Class) objH;
                if (cls != null && !cls.equals(C1038Jz.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                C0358Dl c0358Dl = InterfaceC1960Sv2.B;
                C2911ak1 c2911ak1 = this.b;
                c2911ak1.p(c0358Dl, C1038Jz.class);
                try {
                    objH2 = c2911ak1.h(InterfaceC1960Sv2.A);
                    break;
                } catch (IllegalArgumentException unused2) {
                }
                if (objH2 == null) {
                    c2911ak1.p(InterfaceC1960Sv2.A, C1038Jz.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            default:
                this.b = C2911ak1.g();
                return;
        }
    }
}
