package defpackage;

import android.view.View;

/* JADX INFO: renamed from: kU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5513kU0 extends AbstractC2902ai1 implements InterfaceC7202qm0, InterfaceC2722a30, InterfaceC5941m42, InterfaceC0376Dp1 {
    public InterfaceC0139Bi0 b0;
    public InterfaceC0139Bi0 c0;
    public InterfaceC0139Bi0 d0;
    public float e0;
    public boolean f0;
    public long g0;
    public float h0;
    public float i0;
    public boolean j0;
    public InterfaceC4116fF1 k0;
    public View l0;
    public GY m0;
    public InterfaceC3848eF1 n0;
    public RY p0;
    public C3568dC0 r0;
    public C2053Tt s0;
    public final C9126xy1 o0 = T03.h(null, C8770wd3.X);
    public long q0 = 9205357640488583168L;

    public C5513kU0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, float f, boolean z, long j, float f2, float f3, boolean z2, InterfaceC4116fF1 interfaceC4116fF1) {
        this.b0 = interfaceC0139Bi0;
        this.c0 = interfaceC0139Bi1;
        this.d0 = interfaceC0139Bi2;
        this.e0 = f;
        this.f0 = z;
        this.g0 = j;
        this.h0 = f2;
        this.i0 = f3;
        this.j0 = z2;
        this.k0 = interfaceC4116fF1;
    }

    @Override // defpackage.AbstractC2902ai1
    public final void I0() {
        O();
        this.s0 = Og3.a(0, 0, 7);
        AbstractC5030if3.f(E0(), null, 0, new C5245jU0(this, null), 3);
    }

    @Override // defpackage.AbstractC2902ai1
    public final void J0() {
        InterfaceC3848eF1 interfaceC3848eF1 = this.n0;
        if (interfaceC3848eF1 != null) {
            ((C4384gF1) interfaceC3848eF1).b();
        }
        this.n0 = null;
    }

    @Override // defpackage.InterfaceC0376Dp1
    public final void O() {
        N73.c(this, new C4979iU0(this, 2));
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        c5137j42.f(AbstractC5781lU0.a, new C4979iU0(this, 1));
    }

    public final long Q0() {
        if (this.p0 == null) {
            this.p0 = T03.d(new C4979iU0(this, 0));
        }
        RY ry = this.p0;
        if (ry != null) {
            return ((C1935Sp1) ry.getValue()).a;
        }
        return 9205357640488583168L;
    }

    public final void R0() {
        InterfaceC3848eF1 interfaceC3848eF1 = this.n0;
        if (interfaceC3848eF1 != null) {
            ((C4384gF1) interfaceC3848eF1).b();
        }
        View viewP = this.l0;
        if (viewP == null) {
            viewP = T03.p(this);
        }
        View view = viewP;
        this.l0 = view;
        GY gy = this.m0;
        if (gy == null) {
            gy = S03.h(this).f0;
        }
        GY gy2 = gy;
        this.m0 = gy2;
        this.n0 = this.k0.b(view, this.f0, this.g0, this.h0, this.i0, this.j0, gy2, this.e0);
        T0();
    }

    public final void S0() {
        GY gy = this.m0;
        if (gy == null) {
            gy = S03.h(this).f0;
            this.m0 = gy;
        }
        long j = ((C1935Sp1) this.b0.k(gy)).a;
        long jI = 9205357640488583168L;
        if (!R73.g(j) || !R73.g(Q0())) {
            this.q0 = 9205357640488583168L;
            InterfaceC3848eF1 interfaceC3848eF1 = this.n0;
            if (interfaceC3848eF1 != null) {
                ((C4384gF1) interfaceC3848eF1).b();
                return;
            }
            return;
        }
        this.q0 = C1935Sp1.i(Q0(), j);
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.c0;
        if (interfaceC0139Bi0 != null) {
            long j2 = ((C1935Sp1) interfaceC0139Bi0.k(gy)).a;
            C1935Sp1 c1935Sp1 = new C1935Sp1(j2);
            if (!R73.g(j2)) {
                c1935Sp1 = null;
            }
            if (c1935Sp1 != null) {
                jI = C1935Sp1.i(Q0(), c1935Sp1.a);
            }
        }
        long j3 = jI;
        if (this.n0 == null) {
            R0();
        }
        InterfaceC3848eF1 interfaceC3848eF2 = this.n0;
        if (interfaceC3848eF2 != null) {
            interfaceC3848eF2.a(this.e0, this.q0, j3);
        }
        T0();
    }

    public final void T0() {
        GY gy;
        InterfaceC3848eF1 interfaceC3848eF1 = this.n0;
        if (interfaceC3848eF1 == null || (gy = this.m0) == null) {
            return;
        }
        C4384gF1 c4384gF1 = (C4384gF1) interfaceC3848eF1;
        long jC = c4384gF1.c();
        C3568dC0 c3568dC0 = this.r0;
        if ((c3568dC0 instanceof C3568dC0) && jC == c3568dC0.a) {
            return;
        }
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.d0;
        if (interfaceC0139Bi0 != null) {
            interfaceC0139Bi0.k(new N10(gy.x(Mf3.d(c4384gF1.c()))));
        }
        this.r0 = new C3568dC0(c4384gF1.c());
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        ji0.b();
        C2053Tt c2053Tt = this.s0;
        if (c2053Tt != null) {
            c2053Tt.s(UG2.a);
        }
    }

    @Override // defpackage.InterfaceC7202qm0
    public final void v(AbstractC0472En1 abstractC0472En1) {
        this.o0.setValue(abstractC0472En1);
    }
}
