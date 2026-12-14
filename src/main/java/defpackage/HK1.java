package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class HK1 extends NI2 {
    public static final FK1 s = new FK1();
    public static final ScheduledExecutorServiceC8017tp0 t = AbstractC3162bg3.g();
    public GK1 m;
    public Executor n;
    public C5946m52 o;
    public C0935Iz0 p;
    public C8555vp2 q;
    public C1105Kp2 r;

    public final void C() {
        C0935Iz0 c0935Iz0 = this.p;
        if (c0935Iz0 != null) {
            c0935Iz0.a();
            this.p = null;
        }
        C8555vp2 c8555vp2 = this.q;
        if (c8555vp2 != null) {
            AbstractC3672db3.d();
            c8555vp2.d();
            c8555vp2.o = true;
            this.q = null;
        }
        this.r = null;
    }

    public final C5946m52 D(String str, IK1 ik1, C8540vm c8540vm) {
        Rect rect;
        AbstractC3672db3.d();
        InterfaceC1657Py interfaceC1657PyC = c();
        Objects.requireNonNull(interfaceC1657PyC);
        C();
        Re3.f(null, this.q == null);
        Matrix matrix = this.j;
        boolean zG = interfaceC1657PyC.g();
        Size size = c8540vm.a;
        Rect rect2 = this.i;
        if (rect2 != null) {
            rect = rect2;
        } else {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        C8555vp2 c8555vp2 = new C8555vp2(1, 34, c8540vm, matrix, zG, rect, h(interfaceC1657PyC, l(interfaceC1657PyC)), b(), interfaceC1657PyC.g() && l(interfaceC1657PyC));
        this.q = c8555vp2;
        c8555vp2.a(new RunnableC1963Sw1(this, 1));
        C1105Kp2 c1105Kp2C = this.q.c(interfaceC1657PyC);
        this.r = c1105Kp2C;
        this.p = c1105Kp2C.k;
        if (this.m != null) {
            InterfaceC1657Py interfaceC1657PyC2 = c();
            C8555vp2 c8555vp3 = this.q;
            if (interfaceC1657PyC2 != null && c8555vp3 != null) {
                c8555vp3.g(h(interfaceC1657PyC2, l(interfaceC1657PyC2)), b());
            }
            GK1 gk1 = this.m;
            gk1.getClass();
            C1105Kp2 c1105Kp2 = this.r;
            c1105Kp2.getClass();
            this.n.execute(new RunnableC6485o60(22, gk1, c1105Kp2));
        }
        C5946m52 c5946m52E = C5946m52.e(ik1, c8540vm.a);
        C6236nA c6236nA = c5946m52E.b;
        c6236nA.getClass();
        c6236nA.b.p(C6504oA.k, c8540vm.c);
        LQ lq = c8540vm.d;
        if (lq != null) {
            c6236nA.c(lq);
        }
        if (this.m != null) {
            c5946m52E.c(this.p, c8540vm.b);
        }
        c5946m52E.a(new C4832hw0(this, str, ik1, c8540vm, 2));
        return c5946m52E;
    }

    public final void E(GK1 gk1) {
        AbstractC3672db3.d();
        if (gk1 == null) {
            this.m = null;
            this.c = 2;
            p();
            return;
        }
        this.m = gk1;
        this.n = t;
        C8540vm c8540vm = this.g;
        if ((c8540vm != null ? c8540vm.a : null) != null) {
            C5946m52 c5946m52D = D(e(), (IK1) this.f, this.g);
            this.o = c5946m52D;
            B(c5946m52D.d());
            o();
        }
        n();
    }

    @Override // defpackage.NI2
    public final QI2 f(boolean z, TI2 ti2) {
        s.getClass();
        IK1 ik1 = FK1.a;
        LQ lqA = ti2.a(ik1.m(), 1);
        if (z) {
            lqA = LQ.x(lqA, ik1);
        }
        if (lqA == null) {
            return null;
        }
        return new IK1(C7239qv1.e(((C8849ww0) j(lqA)).b));
    }

    @Override // defpackage.NI2
    public final int h(InterfaceC1657Py interfaceC1657Py, boolean z) {
        if (interfaceC1657Py.g()) {
            return super.h(interfaceC1657Py, z);
        }
        return 0;
    }

    @Override // defpackage.NI2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.NI2
    public final PI2 j(LQ lq) {
        return new C8849ww0(C2911ak1.i(lq), 1);
    }

    @Override // defpackage.NI2
    public final QI2 s(InterfaceC1449Ny interfaceC1449Ny, PI2 pi2) {
        ((C2911ak1) pi2.a()).p(InterfaceC9657zx0.k, 34);
        return pi2.b();
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // defpackage.NI2
    public final C8540vm v(LQ lq) {
        this.o.b(lq);
        B(this.o.d());
        C5410k52 c5410k52A = this.g.a();
        c5410k52A.R = lq;
        return c5410k52A.e();
    }

    @Override // defpackage.NI2
    public final C8540vm w(C8540vm c8540vm) {
        C5946m52 c5946m52D = D(e(), (IK1) this.f, c8540vm);
        this.o = c5946m52D;
        B(c5946m52D.d());
        return c8540vm;
    }

    @Override // defpackage.NI2
    public final void x() {
        C();
    }

    @Override // defpackage.NI2
    public final void z(Rect rect) {
        this.i = rect;
        InterfaceC1657Py interfaceC1657PyC = c();
        C8555vp2 c8555vp2 = this.q;
        if (interfaceC1657PyC == null || c8555vp2 == null) {
            return;
        }
        c8555vp2.g(h(interfaceC1657PyC, l(interfaceC1657PyC)), b());
    }
}
