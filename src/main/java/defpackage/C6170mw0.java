package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageReader;
import android.util.Range;
import android.util.Size;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: mw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6170mw0 extends NI2 {
    public static final C5634kw0 r = new C5634kw0();
    public final AbstractC6974pw0 m;
    public final Object n;
    public InterfaceC5098iw0 o;
    public C5946m52 p;
    public C0935Iz0 q;

    public C6170mw0(C7509rw0 c7509rw0) {
        super(c7509rw0);
        this.n = new Object();
        if (((Integer) ((C7509rw0) this.f).d(C7509rw0.P, 0)).intValue() == 1) {
            this.m = new C7242qw0();
        } else {
            this.m = new C8313uw0((Executor) c7509rw0.d(InterfaceC5975mB2.C, AbstractC3162bg3.c()));
        }
        this.m.R = E();
        this.m.S = ((Boolean) ((C7509rw0) this.f).d(C7509rw0.U, Boolean.FALSE)).booleanValue();
    }

    public final void C() {
        synchronized (this.n) {
            AbstractC6974pw0 abstractC6974pw0 = this.m;
            abstractC6974pw0.c();
            synchronized (abstractC6974pw0.f0) {
                abstractC6974pw0.O = null;
                abstractC6974pw0.U = null;
            }
            if (this.o != null) {
                this.c = 2;
                p();
            }
            this.o = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0097  */
    public final C5946m52 D(String str, C7509rw0 c7509rw0, C8540vm c8540vm) {
        boolean z;
        AbstractC3672db3.d();
        Size size = c8540vm.a;
        Executor executor = (Executor) c7509rw0.d(InterfaceC5975mB2.C, AbstractC3162bg3.c());
        executor.getClass();
        boolean z2 = true;
        int iIntValue = ((Integer) ((C7509rw0) this.f).d(C7509rw0.P, 0)).intValue() == 1 ? ((Integer) ((C7509rw0) this.f).d(C7509rw0.Q, 6)).intValue() : 4;
        AbstractC9355yo2.m(c7509rw0.d(C7509rw0.R, null));
        C7937tX1 c7937tX1 = new C7937tX1(new C7416rb(ImageReader.newInstance(size.getWidth(), size.getHeight(), this.f.o(), iIntValue)));
        if (c() != null) {
            InterfaceC1657Py interfaceC1657PyC = c();
            if (!((Boolean) ((C7509rw0) this.f).d(C7509rw0.U, Boolean.FALSE)).booleanValue() || h(interfaceC1657PyC, false) % 180 == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        int height = z ? size.getHeight() : size.getWidth();
        int width = z ? size.getWidth() : size.getHeight();
        int i = E() == 2 ? 1 : 35;
        boolean z3 = this.f.o() == 35 && E() == 2;
        if (this.f.o() != 35 || ((c() == null || h(c(), false) == 0) && !Boolean.TRUE.equals((Boolean) ((C7509rw0) this.f).d(C7509rw0.T, null)))) {
            z2 = false;
        }
        C7937tX1 c7937tX2 = (z3 || z2) ? new C7937tX1(new C7416rb(ImageReader.newInstance(height, width, i, c7937tX1.q()))) : null;
        if (c7937tX2 != null) {
            AbstractC6974pw0 abstractC6974pw0 = this.m;
            synchronized (abstractC6974pw0.f0) {
                abstractC6974pw0.V = c7937tX2;
            }
        }
        InterfaceC1657Py interfaceC1657PyC2 = c();
        if (interfaceC1657PyC2 != null) {
            this.m.P = h(interfaceC1657PyC2, false);
        }
        c7937tX1.n(this.m, executor);
        C5946m52 c5946m52E = C5946m52.e(c7509rw0, c8540vm.a);
        LQ lq = c8540vm.d;
        if (lq != null) {
            c5946m52E.b.c(lq);
        }
        C0935Iz0 c0935Iz0 = this.q;
        if (c0935Iz0 != null) {
            c0935Iz0.a();
        }
        C0935Iz0 c0935Iz1 = new C0935Iz0(c7937tX1.c(), size, this.f.o());
        this.q = c0935Iz1;
        Z03.h(c0935Iz1.e).a(new RunnableC6485o60(13, c7937tX1, c7937tX2), AbstractC3162bg3.g());
        Range range = c8540vm.c;
        C6236nA c6236nA = c5946m52E.b;
        c6236nA.getClass();
        c6236nA.b.p(C6504oA.k, range);
        c5946m52E.c(this.q, c8540vm.b);
        c5946m52E.a(new C4832hw0(this, str, c7509rw0, c8540vm, 0));
        return c5946m52E;
    }

    public final int E() {
        return ((Integer) ((C7509rw0) this.f).d(C7509rw0.S, 1)).intValue();
    }

    public final void F(Executor executor, InterfaceC5098iw0 interfaceC5098iw0) {
        synchronized (this.n) {
            try {
                AbstractC6974pw0 abstractC6974pw0 = this.m;
                O2 o2 = new O2(interfaceC5098iw0, 15);
                synchronized (abstractC6974pw0.f0) {
                    abstractC6974pw0.O = o2;
                    abstractC6974pw0.U = executor;
                }
                if (this.o == null) {
                    n();
                }
                this.o = interfaceC5098iw0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.NI2
    public final QI2 f(boolean z, TI2 ti2) {
        r.getClass();
        C7509rw0 c7509rw0 = C5634kw0.a;
        LQ lqA = ti2.a(c7509rw0.m(), 1);
        if (z) {
            lqA = LQ.x(lqA, c7509rw0);
        }
        if (lqA == null) {
            return null;
        }
        return new C7509rw0(C7239qv1.e(((C7575sA) j(lqA)).b));
    }

    @Override // defpackage.NI2
    public final PI2 j(LQ lq) {
        return new C7575sA(C2911ak1.i(lq), 1);
    }

    @Override // defpackage.NI2
    public final void q() {
        this.m.g0 = true;
    }

    @Override // defpackage.NI2
    public final QI2 s(InterfaceC1449Ny interfaceC1449Ny, PI2 pi2) {
        Boolean bool = (Boolean) ((C7509rw0) this.f).d(C7509rw0.T, null);
        boolean zC = interfaceC1449Ny.l().c(InterfaceC0392Dt1.class);
        AbstractC6974pw0 abstractC6974pw0 = this.m;
        if (bool != null) {
            zC = bool.booleanValue();
        }
        abstractC6974pw0.T = zC;
        synchronized (this.n) {
        }
        return pi2.b();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(g());
    }

    @Override // defpackage.NI2
    public final C8540vm v(LQ lq) {
        this.p.b(lq);
        B(this.p.d());
        C5410k52 c5410k52A = this.g.a();
        c5410k52A.R = lq;
        return c5410k52A.e();
    }

    @Override // defpackage.NI2
    public final C8540vm w(C8540vm c8540vm) {
        C5946m52 c5946m52D = D(e(), (C7509rw0) this.f, c8540vm);
        this.p = c5946m52D;
        B(c5946m52D.d());
        return c8540vm;
    }

    @Override // defpackage.NI2
    public final void x() {
        AbstractC3672db3.d();
        C0935Iz0 c0935Iz0 = this.q;
        if (c0935Iz0 != null) {
            c0935Iz0.a();
            this.q = null;
        }
        AbstractC6974pw0 abstractC6974pw0 = this.m;
        abstractC6974pw0.g0 = false;
        abstractC6974pw0.c();
    }

    @Override // defpackage.NI2
    public final void y(Matrix matrix) {
        super.y(matrix);
        AbstractC6974pw0 abstractC6974pw0 = this.m;
        synchronized (abstractC6974pw0.f0) {
            abstractC6974pw0.Z = matrix;
            abstractC6974pw0.a0 = new Matrix(abstractC6974pw0.Z);
        }
    }

    @Override // defpackage.NI2
    public final void z(Rect rect) {
        this.i = rect;
        AbstractC6974pw0 abstractC6974pw0 = this.m;
        synchronized (abstractC6974pw0.f0) {
            abstractC6974pw0.X = rect;
            abstractC6974pw0.Y = new Rect(abstractC6974pw0.X);
        }
    }
}
