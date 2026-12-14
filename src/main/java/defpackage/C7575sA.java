package defpackage;

import java.util.UUID;

/* JADX INFO: renamed from: sA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7575sA implements P80, PI2 {
    public final /* synthetic */ int a;
    public final C2911ak1 b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7575sA(int i) {
        this(C2911ak1.g(), 1);
        this.a = i;
        switch (i) {
            case 1:
                break;
            default:
                this.b = C2911ak1.g();
                break;
        }
    }

    public static C7575sA d(LQ lq) {
        C7575sA c7575sA = new C7575sA(0);
        lq.l(new C1445Nx(2, c7575sA, lq));
        return c7575sA;
    }

    @Override // defpackage.P80
    public final InterfaceC1080Kj1 a() {
        switch (this.a) {
            case 0:
                throw null;
            case 1:
                return this.b;
            default:
                return this.b;
        }
    }

    @Override // defpackage.PI2
    public QI2 b() {
        switch (this.a) {
            case 1:
                return new C7509rw0(C7239qv1.e(this.b));
            default:
                return new C3606dL2(C7239qv1.e(this.b));
        }
    }

    public C6170mw0 c() {
        C7509rw0 c7509rw0 = new C7509rw0(C7239qv1.e(this.b));
        InterfaceC0199Bx0.v(c7509rw0);
        return new C6170mw0(c7509rw0);
    }

    public void e() {
        this.b.p(C7509rw0.P, 0);
    }

    public void f() {
        this.b.p(C7509rw0.S, 2);
    }

    public C7575sA(C2911ak1 c2911ak1, int i) {
        Object objH;
        Object objH2;
        this.a = i;
        switch (i) {
            case 2:
                this.b = c2911ak1;
                if (c2911ak1.O.containsKey(C3606dL2.P)) {
                    Object objH3 = null;
                    try {
                        objH = c2911ak1.h(InterfaceC1960Sv2.B);
                        break;
                    } catch (IllegalArgumentException unused) {
                        objH = null;
                    }
                    Class cls = (Class) objH;
                    if (cls != null && !cls.equals(C3338cL2.class)) {
                        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                    }
                    C0358Dl c0358Dl = InterfaceC1960Sv2.B;
                    C2911ak1 c2911ak2 = this.b;
                    c2911ak2.p(c0358Dl, C3338cL2.class);
                    try {
                        objH3 = c2911ak2.h(InterfaceC1960Sv2.A);
                        break;
                    } catch (IllegalArgumentException unused2) {
                    }
                    if (objH3 == null) {
                        c2911ak2.p(InterfaceC1960Sv2.A, C3338cL2.class.getCanonicalName() + "-" + UUID.randomUUID());
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("VideoOutput is required");
            default:
                this.b = c2911ak1;
                Object objH4 = null;
                try {
                    objH2 = c2911ak1.h(InterfaceC1960Sv2.B);
                    break;
                } catch (IllegalArgumentException unused3) {
                    objH2 = null;
                }
                Class cls2 = (Class) objH2;
                if (cls2 != null && !cls2.equals(C6170mw0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                C0358Dl c0358Dl2 = InterfaceC1960Sv2.B;
                C2911ak1 c2911ak3 = this.b;
                c2911ak3.p(c0358Dl2, C6170mw0.class);
                try {
                    objH4 = c2911ak3.h(InterfaceC1960Sv2.A);
                    break;
                } catch (IllegalArgumentException unused4) {
                }
                if (objH4 == null) {
                    c2911ak3.p(InterfaceC1960Sv2.A, C6170mw0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7575sA(InterfaceC6283nL2 interfaceC6283nL2) {
        this.a = 2;
        C2911ak1 c2911ak1G = C2911ak1.g();
        c2911ak1G.p(C3606dL2.P, interfaceC6283nL2);
        this(c2911ak1G, 2);
    }
}
