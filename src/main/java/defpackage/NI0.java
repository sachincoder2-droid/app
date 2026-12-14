package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class NI0 extends AbstractC4380gE1 implements InterfaceC2299Wc1, InterfaceC3019b9, InterfaceC9061xi1 {
    public boolean T;
    public boolean W;
    public boolean X;
    public boolean Z;
    public InterfaceC0139Bi0 b0;
    public C1091Km0 c0;
    public float d0;
    public Object f0;
    public boolean g0;
    public boolean h0;
    public boolean l0;
    public float n0;
    public boolean o0;
    public InterfaceC0139Bi0 p0;
    public C1091Km0 q0;
    public float s0;
    public final C1458Oa0 t0;
    public boolean u0;
    public final /* synthetic */ OI0 v0;
    public int U = Reader.READ_DONE;
    public int V = Reader.READ_DONE;
    public int Y = 3;
    public long a0 = 0;
    public boolean e0 = true;
    public final II0 i0 = new II0(this, 0);
    public final C8266uk1 j0 = new C8266uk1(new NI0[16]);
    public boolean k0 = true;
    public final QA0 m0 = new QA0(this, 4);
    public long r0 = 0;

    public NI0(OI0 oi0) {
        this.v0 = oi0;
        this.t0 = new C1458Oa0(10, oi0, this);
    }

    public final void E0() {
        if (this.g0) {
            int i = 0;
            this.g0 = false;
            OI0 oi0 = this.v0;
            C8711wQ c8711wQ = oi0.a.k0;
            AbstractC0472En1 abstractC0472En1 = ((IA0) c8711wQ.c).b0;
            for (AbstractC0472En1 abstractC0472En2 = (AbstractC0472En1) c8711wQ.d; !AbstractC2894ag3.b(abstractC0472En2, abstractC0472En1) && abstractC0472En2 != null; abstractC0472En2 = abstractC0472En2.b0) {
                if (abstractC0472En2.s0 != null) {
                    if (abstractC0472En2.t0 != null) {
                        abstractC0472En2.t0 = null;
                    }
                    abstractC0472En2.v1(null, false);
                    abstractC0472En2.Z.T(false);
                }
            }
            C8266uk1 c8266uk1V = oi0.a.v();
            int i2 = c8266uk1V.Q;
            if (i2 > 0) {
                Object[] objArr = c8266uk1V.O;
                do {
                    ((HI0) objArr[i]).l0.r.E0();
                    i++;
                } while (i < i2);
            }
        }
    }

    public final void F0() {
        C8266uk1 c8266uk1V;
        int i;
        OI0 oi0 = this.v0;
        if (oi0.n <= 0 || (i = (c8266uk1V = oi0.a.v()).Q) <= 0) {
            return;
        }
        Object[] objArr = c8266uk1V.O;
        int i2 = 0;
        do {
            HI0 hi0 = (HI0) objArr[i2];
            OI0 oi1 = hi0.l0;
            if ((oi1.l || oi1.m) && !oi1.e) {
                hi0.T(false);
            }
            oi1.r.F0();
            i2++;
        } while (i2 < i);
    }

    public final void G0() {
        int i;
        OI0 oi0 = this.v0;
        HI0.U(oi0.a, false, 7);
        HI0 hi0 = oi0.a;
        HI0 hi0S = hi0.s();
        if (hi0S == null || hi0.v0 != 3) {
            return;
        }
        int iC = AbstractC0094Ax.C(hi0S.l0.c);
        if (iC != 0) {
            i = 2;
            if (iC != 2) {
                i = hi0S.v0;
            }
        } else {
            i = 1;
        }
        hi0.v0 = i;
    }

    public final void H0() {
        this.o0 = true;
        OI0 oi0 = this.v0;
        HI0 hi0S = oi0.a.s();
        float f = m().m0;
        C8711wQ c8711wQ = oi0.a.k0;
        AbstractC0472En1 abstractC0472En1 = (AbstractC0472En1) c8711wQ.d;
        while (abstractC0472En1 != ((IA0) c8711wQ.c)) {
            DI0 di0 = (DI0) abstractC0472En1;
            f += di0.m0;
            abstractC0472En1 = di0.b0;
        }
        if (f != this.n0) {
            this.n0 = f;
            if (hi0S != null) {
                hi0S.L();
            }
            if (hi0S != null) {
                hi0S.y();
            }
        }
        if (!this.g0) {
            if (hi0S != null) {
                hi0S.y();
            }
            x0();
            if (this.T && hi0S != null) {
                hi0S.T(false);
            }
        }
        if (hi0S == null) {
            this.V = 0;
        } else if (!this.T) {
            OI0 oi1 = hi0S.l0;
            if (oi1.c == 3) {
                if (this.V != Integer.MAX_VALUE) {
                    Cf3.d("Place was called on a node which was placed already");
                    throw null;
                }
                int i = oi1.k;
                this.V = i;
                oi1.k = i + 1;
            }
        }
        r();
    }

    public final void I0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0, C1091Km0 c1091Km0) {
        OI0 oi0 = this.v0;
        HI0 hi0 = oi0.a;
        if (!(!hi0.u0)) {
            Cf3.c("place is called on a deactivated node");
            throw null;
        }
        oi0.c = 3;
        this.a0 = j;
        this.d0 = f;
        this.b0 = interfaceC0139Bi0;
        this.c0 = c1091Km0;
        this.X = true;
        this.o0 = false;
        InterfaceC1443Nw1 interfaceC1443Nw1A = KI0.a(hi0);
        if (oi0.e || !this.g0) {
            this.i0.g = false;
            oi0.d(false);
            this.p0 = interfaceC0139Bi0;
            this.r0 = j;
            this.s0 = f;
            this.q0 = c1091Km0;
            C2587Yw1 snapshotObserver = ((C6608oa) interfaceC1443Nw1A).getSnapshotObserver();
            snapshotObserver.a(oi0.a, snapshotObserver.f, this.t0);
        } else {
            AbstractC0472En1 abstractC0472En1A = oi0.a();
            abstractC0472En1A.n1(WB0.c(j, abstractC0472En1A.S), f, interfaceC0139Bi0, c1091Km0);
            H0();
        }
        oi0.c = 5;
    }

    public final void J0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0, C1091Km0 c1091Km0) {
        AbstractC4112fE1 placementScope;
        this.h0 = true;
        boolean zA = WB0.a(j, this.a0);
        boolean z = false;
        OI0 oi0 = this.v0;
        if (!zA || this.u0) {
            if (oi0.m || oi0.l || this.u0) {
                oi0.e = true;
                this.u0 = false;
            }
            F0();
        }
        if (Vg3.c(oi0.a)) {
            AbstractC0472En1 abstractC0472En1 = oi0.a().c0;
            HI0 hi0 = oi0.a;
            if (abstractC0472En1 == null || (placementScope = abstractC0472En1.W) == null) {
                placementScope = ((C6608oa) KI0.a(hi0)).getPlacementScope();
            }
            MI0 mi0 = oi0.s;
            HI0 hi0S = hi0.s();
            if (hi0S != null) {
                hi0S.l0.j = 0;
            }
            mi0.V = Reader.READ_DONE;
            AbstractC4112fE1.d(placementScope, mi0, (int) (j >> 32), (int) (4294967295L & j));
        }
        MI0 mi1 = oi0.s;
        if (mi1 != null && !mi1.Y) {
            z = true;
        }
        if (true ^ z) {
            I0(j, f, interfaceC0139Bi0, c1091Km0);
        } else {
            Cf3.d("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    public final boolean K0(long j) {
        OI0 oi0 = this.v0;
        HI0 hi0 = oi0.a;
        boolean z = true;
        if (!(!hi0.u0)) {
            Cf3.c("measure is called on a deactivated node");
            throw null;
        }
        InterfaceC1443Nw1 interfaceC1443Nw1A = KI0.a(hi0);
        HI0 hi1 = oi0.a;
        HI0 hi0S = hi1.s();
        hi1.j0 = hi1.j0 || (hi0S != null && hi0S.j0);
        if (!hi1.l0.d && C5772lS.c(this.R, j)) {
            ((C6608oa) interfaceC1443Nw1A).y0.f(hi1, false);
            hi1.W();
            return false;
        }
        this.i0.f = false;
        C8266uk1 c8266uk1V = hi1.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                ((HI0) objArr[i2]).l0.r.i0.c = false;
                i2++;
            } while (i2 < i);
        }
        this.W = true;
        long j2 = oi0.a().Q;
        s0(j);
        if (oi0.c != 5) {
            Cf3.d("layout state is not idle before measure starts");
            throw null;
        }
        oi0.c = 1;
        oi0.d = false;
        oi0.t = j;
        C2587Yw1 snapshotObserver = ((C6608oa) KI0.a(hi1)).getSnapshotObserver();
        snapshotObserver.a(hi1, snapshotObserver.c, oi0.u);
        if (oi0.c == 1) {
            oi0.e = true;
            oi0.f = true;
            oi0.c = 5;
        }
        if (C3568dC0.a(oi0.a().Q, j2) && oi0.a().O == this.O && oi0.a().P == this.P) {
            z = false;
        }
        q0(Mf3.a(oi0.a().O, oi0.a().P));
        return z;
    }

    @Override // defpackage.InterfaceC9061xi1
    public final void R(boolean z) {
        OI0 oi0 = this.v0;
        boolean z2 = oi0.a().T;
        if (z != z2) {
            oi0.a().T = z2;
            this.u0 = true;
        }
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        G0();
        return this.v0.a().X(i);
    }

    @Override // defpackage.InterfaceC3019b9
    public final void Y() {
        HI0.U(this.v0.a, false, 7);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        G0();
        return this.v0.a().Z(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        G0();
        return this.v0.a().a0(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        int i;
        OI0 oi0 = this.v0;
        HI0 hi0 = oi0.a;
        if (hi0.v0 == 3) {
            hi0.f();
        }
        HI0 hi1 = oi0.a;
        if (Vg3.c(hi1)) {
            MI0 mi0 = oi0.s;
            mi0.W = 3;
            mi0.b(j);
        }
        HI0 hi0S = hi1.s();
        if (hi0S == null) {
            this.Y = 3;
        } else {
            if (this.Y != 3 && !hi1.j0) {
                Cf3.d("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            OI0 oi1 = hi0S.l0;
            int iC = AbstractC0094Ax.C(oi1.c);
            if (iC != 0) {
                i = 2;
                if (iC != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0707Gu0.t(oi1.c)));
                }
            } else {
                i = 1;
            }
            this.Y = i;
        }
        K0(j);
        return this;
    }

    @Override // defpackage.InterfaceC3019b9
    public final II0 c() {
        return this.i0;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int c0(C4012es0 c4012es0) {
        OI0 oi0 = this.v0;
        HI0 hi0S = oi0.a.s();
        int i = hi0S != null ? hi0S.l0.c : 0;
        II0 ii0 = this.i0;
        if (i == 1) {
            ii0.c = true;
        } else {
            HI0 hi0S2 = oi0.a.s();
            if ((hi0S2 != null ? hi0S2.l0.c : 0) == 3) {
                ii0.d = true;
            }
        }
        this.Z = true;
        int iC0 = oi0.a().c0(c4012es0);
        this.Z = false;
        return iC0;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        G0();
        return this.v0.a().e(i);
    }

    @Override // defpackage.InterfaceC3019b9
    public final void h(I i) throws Throwable {
        C8266uk1 c8266uk1V = this.v0.a.v();
        int i2 = c8266uk1V.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk1V.O;
            int i3 = 0;
            do {
                i.k(((HI0) objArr[i3]).l0.r);
                i3++;
            } while (i3 < i2);
        }
    }

    @Override // defpackage.AbstractC4380gE1, defpackage.InterfaceC2299Wc1
    public final Object i() {
        return this.f0;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int k0() {
        return this.v0.a().k0();
    }

    @Override // defpackage.InterfaceC3019b9
    public final IA0 m() {
        return (IA0) this.v0.a.k0.c;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int m0() {
        return this.v0.a().m0();
    }

    @Override // defpackage.InterfaceC3019b9
    public final InterfaceC3019b9 o() {
        OI0 oi0;
        HI0 hi0S = this.v0.a.s();
        if (hi0S == null || (oi0 = hi0S.l0) == null) {
            return null;
        }
        return oi0.r;
    }

    @Override // defpackage.AbstractC4380gE1
    public final void p0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        J0(j, f, interfaceC0139Bi0, null);
    }

    @Override // defpackage.InterfaceC3019b9
    public final void r() {
        C8266uk1 c8266uk1V;
        int i;
        this.l0 = true;
        II0 ii0 = this.i0;
        ii0.i();
        OI0 oi0 = this.v0;
        boolean z = oi0.e;
        HI0 hi0 = oi0.a;
        if (z && (i = (c8266uk1V = hi0.v()).Q) > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                OI0 oi1 = hi1.l0;
                if (oi1.d && oi1.r.Y == 1 && HI0.N(hi1)) {
                    HI0.U(hi0, false, 7);
                }
                i2++;
            } while (i2 < i);
        }
        if (oi0.f || (!this.Z && !m().V && oi0.e)) {
            oi0.e = false;
            int i3 = oi0.c;
            oi0.c = 3;
            oi0.e(false);
            C2587Yw1 snapshotObserver = ((C6608oa) KI0.a(hi0)).getSnapshotObserver();
            snapshotObserver.a(hi0, snapshotObserver.e, this.m0);
            oi0.c = i3;
            if (m().V && oi0.l) {
                requestLayout();
            }
            oi0.f = false;
        }
        if (ii0.d) {
            ii0.e = true;
        }
        if (ii0.b && ii0.f()) {
            ii0.h();
        }
        this.l0 = false;
    }

    @Override // defpackage.InterfaceC3019b9
    public final void requestLayout() {
        this.v0.a.T(false);
    }

    @Override // defpackage.InterfaceC3019b9
    public final boolean s() {
        return this.g0;
    }

    public final List t0() {
        OI0 oi0 = this.v0;
        oi0.a.d0();
        boolean z = this.k0;
        C8266uk1 c8266uk1 = this.j0;
        if (!z) {
            return c8266uk1.g();
        }
        HI0 hi0 = oi0.a;
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (c8266uk1.Q <= i2) {
                    c8266uk1.c(hi1.l0.r);
                } else {
                    NI0 ni0 = hi1.l0.r;
                    Object[] objArr2 = c8266uk1.O;
                    Object obj = objArr2[i2];
                    objArr2[i2] = ni0;
                }
                i2++;
            } while (i2 < i);
        }
        c8266uk1.p(hi0.n().size(), c8266uk1.Q);
        this.k0 = false;
        return c8266uk1.g();
    }

    public final void x0() {
        boolean z = this.g0;
        this.g0 = true;
        HI0 hi0 = this.v0.a;
        if (!z) {
            OI0 oi0 = hi0.l0;
            if (oi0.d) {
                HI0.U(hi0, true, 6);
            } else if (oi0.g) {
                HI0.S(hi0, true, 6);
            }
        }
        C8711wQ c8711wQ = hi0.k0;
        AbstractC0472En1 abstractC0472En1 = ((IA0) c8711wQ.c).b0;
        for (AbstractC0472En1 abstractC0472En2 = (AbstractC0472En1) c8711wQ.d; !AbstractC2894ag3.b(abstractC0472En2, abstractC0472En1) && abstractC0472En2 != null; abstractC0472En2 = abstractC0472En2.b0) {
            if (abstractC0472En2.r0) {
                abstractC0472En2.f1();
            }
        }
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (hi1.t() != Integer.MAX_VALUE) {
                    hi1.l0.r.x0();
                    HI0.V(hi1);
                }
                i2++;
            } while (i2 < i);
        }
    }
}
