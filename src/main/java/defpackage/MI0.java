package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class MI0 extends AbstractC4380gE1 implements InterfaceC2299Wc1, InterfaceC3019b9, InterfaceC9061xi1 {
    public boolean T;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public C5772lS a0;
    public InterfaceC0139Bi0 c0;
    public C1091Km0 d0;
    public boolean e0;
    public boolean i0;
    public Object k0;
    public boolean l0;
    public final /* synthetic */ OI0 m0;
    public int U = Reader.READ_DONE;
    public int V = Reader.READ_DONE;
    public int W = 3;
    public long b0 = 0;
    public final II0 f0 = new II0(this, 1);
    public final C8266uk1 g0 = new C8266uk1(new MI0[16]);
    public boolean h0 = true;
    public boolean j0 = true;

    public MI0(OI0 oi0) {
        this.m0 = oi0;
        this.k0 = oi0.r.f0;
    }

    public final void E0() {
        C8266uk1 c8266uk1V;
        int i;
        OI0 oi0 = this.m0;
        if (oi0.q <= 0 || (i = (c8266uk1V = oi0.a.v()).Q) <= 0) {
            return;
        }
        Object[] objArr = c8266uk1V.O;
        int i2 = 0;
        do {
            HI0 hi0 = (HI0) objArr[i2];
            OI0 oi1 = hi0.l0;
            if ((oi1.o || oi1.p) && !oi1.h) {
                hi0.R(false);
            }
            MI0 mi0 = oi1.s;
            if (mi0 != null) {
                mi0.E0();
            }
            i2++;
        } while (i2 < i);
    }

    public final void F0() {
        int i;
        OI0 oi0 = this.m0;
        HI0.S(oi0.a, false, 7);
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

    public final void G0() {
        OI0 oi0;
        int i;
        this.l0 = true;
        HI0 hi0S = this.m0.a.s();
        if (!this.e0) {
            t0();
            if (this.T && hi0S != null) {
                hi0S.R(false);
            }
        }
        if (hi0S == null) {
            this.V = 0;
        } else if (!this.T && ((i = (oi0 = hi0S.l0).c) == 3 || i == 4)) {
            if (this.V != Integer.MAX_VALUE) {
                Cf3.d("Place was called on a node which was placed already");
                throw null;
            }
            int i2 = oi0.j;
            this.V = i2;
            oi0.j = i2 + 1;
        }
        r();
    }

    public final void H0(long j, InterfaceC0139Bi0 interfaceC0139Bi0, C1091Km0 c1091Km0) {
        OI0 oi0 = this.m0;
        if (!(!oi0.a.u0)) {
            Cf3.c("place is called on a deactivated node");
            throw null;
        }
        oi0.c = 4;
        this.Y = true;
        this.l0 = false;
        if (!WB0.a(j, this.b0)) {
            if (oi0.p || oi0.o) {
                oi0.h = true;
            }
            E0();
        }
        HI0 hi0 = oi0.a;
        InterfaceC1443Nw1 interfaceC1443Nw1A = KI0.a(hi0);
        if (oi0.h || !this.e0) {
            oi0.f(false);
            this.f0.g = false;
            C2587Yw1 snapshotObserver = ((C6608oa) interfaceC1443Nw1A).getSnapshotObserver();
            LI0 li0 = new LI0(oi0, interfaceC1443Nw1A, j, 0);
            snapshotObserver.getClass();
            if (hi0.Q != null) {
                snapshotObserver.a(hi0, snapshotObserver.g, li0);
            } else {
                snapshotObserver.a(hi0, snapshotObserver.f, li0);
            }
        } else {
            HR0 hr0X0 = oi0.a().X0();
            hr0X0.P0(WB0.c(j, hr0X0.S));
            G0();
        }
        this.b0 = j;
        this.c0 = interfaceC0139Bi0;
        this.d0 = c1091Km0;
        oi0.c = 5;
    }

    public final boolean I0(long j) {
        OI0 oi0 = this.m0;
        HI0 hi0 = oi0.a;
        if (!(!hi0.u0)) {
            Cf3.c("measure is called on a deactivated node");
            throw null;
        }
        HI0 hi0S = hi0.s();
        HI0 hi1 = oi0.a;
        hi1.j0 = hi1.j0 || (hi0S != null && hi0S.j0);
        if (!hi1.l0.g) {
            C5772lS c5772lS = this.a0;
            if (c5772lS == null ? false : C5772lS.c(c5772lS.a, j)) {
                InterfaceC1443Nw1 interfaceC1443Nw1 = hi1.W;
                if (interfaceC1443Nw1 != null) {
                    ((C6608oa) interfaceC1443Nw1).y0.f(hi1, true);
                }
                hi1.W();
                return false;
            }
        }
        this.a0 = new C5772lS(j);
        s0(j);
        this.f0.f = false;
        C8266uk1 c8266uk1V = hi1.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                ((HI0) objArr[i2]).l0.s.f0.c = false;
                i2++;
            } while (i2 < i);
        }
        long jA = this.Z ? this.Q : Mf3.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.Z = true;
        HR0 hr0X0 = oi0.a().X0();
        if (!(hr0X0 != null)) {
            Cf3.d("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        oi0.c = 2;
        oi0.g = false;
        C2587Yw1 snapshotObserver = ((C6608oa) KI0.a(hi1)).getSnapshotObserver();
        C8493vc c8493vc = new C8493vc(oi0, j, 1);
        snapshotObserver.getClass();
        if (hi1.Q != null) {
            snapshotObserver.a(hi1, snapshotObserver.b, c8493vc);
        } else {
            snapshotObserver.a(hi1, snapshotObserver.c, c8493vc);
        }
        oi0.h = true;
        oi0.i = true;
        if (Vg3.c(hi1)) {
            oi0.e = true;
            oi0.f = true;
        } else {
            oi0.d = true;
        }
        oi0.c = 5;
        q0(Mf3.a(hr0X0.O, hr0X0.P));
        return (((int) (jA >> 32)) == hr0X0.O && ((int) (4294967295L & jA)) == hr0X0.P) ? false : true;
    }

    @Override // defpackage.InterfaceC9061xi1
    public final void R(boolean z) {
        HR0 hr0X0;
        OI0 oi0 = this.m0;
        HR0 hr0X1 = oi0.a().X0();
        if (Boolean.valueOf(z).equals(hr0X1 != null ? Boolean.valueOf(hr0X1.T) : null) || (hr0X0 = oi0.a().X0()) == null) {
            return;
        }
        hr0X0.T = z;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        F0();
        return this.m0.a().X0().X(i);
    }

    @Override // defpackage.InterfaceC3019b9
    public final void Y() {
        HI0.S(this.m0.a, false, 7);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        F0();
        return this.m0.a().X0().Z(i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        F0();
        return this.m0.a().X0().a0(i);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        OI0 oi0 = this.m0;
        HI0 hi0S = oi0.a.s();
        int i = hi0S != null ? hi0S.l0.c : 0;
        int i2 = 2;
        HI0 hi0 = oi0.a;
        if (i == 2) {
            oi0.b = false;
        } else {
            HI0 hi0S2 = hi0.s();
            if ((hi0S2 != null ? hi0S2.l0.c : 0) == 4) {
                oi0.b = false;
            }
        }
        HI0 hi0S3 = hi0.s();
        if (hi0S3 == null) {
            this.W = 3;
        } else {
            if (this.W != 3 && !hi0.j0) {
                Cf3.d("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            OI0 oi1 = hi0S3.l0;
            int iC = AbstractC0094Ax.C(oi1.c);
            if (iC == 0 || iC == 1) {
                i2 = 1;
            } else if (iC != 2 && iC != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0707Gu0.t(oi1.c)));
            }
            this.W = i2;
        }
        if (hi0.v0 == 3) {
            hi0.f();
        }
        I0(j);
        return this;
    }

    @Override // defpackage.InterfaceC3019b9
    public final II0 c() {
        return this.f0;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int c0(C4012es0 c4012es0) {
        OI0 oi0 = this.m0;
        HI0 hi0S = oi0.a.s();
        int i = hi0S != null ? hi0S.l0.c : 0;
        II0 ii0 = this.f0;
        if (i == 2) {
            ii0.c = true;
        } else {
            HI0 hi0S2 = oi0.a.s();
            if ((hi0S2 != null ? hi0S2.l0.c : 0) == 4) {
                ii0.d = true;
            }
        }
        this.X = true;
        int iC0 = oi0.a().X0().c0(c4012es0);
        this.X = false;
        return iC0;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        F0();
        return this.m0.a().X0().e(i);
    }

    @Override // defpackage.InterfaceC3019b9
    public final void h(I i) throws Throwable {
        C8266uk1 c8266uk1V = this.m0.a.v();
        int i2 = c8266uk1V.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk1V.O;
            int i3 = 0;
            do {
                i.k(((HI0) objArr[i3]).l0.s);
                i3++;
            } while (i3 < i2);
        }
    }

    @Override // defpackage.AbstractC4380gE1, defpackage.InterfaceC2299Wc1
    public final Object i() {
        return this.k0;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int k0() {
        return this.m0.a().X0().k0();
    }

    @Override // defpackage.InterfaceC3019b9
    public final IA0 m() {
        return (IA0) this.m0.a.k0.c;
    }

    @Override // defpackage.AbstractC4380gE1
    public final int m0() {
        return this.m0.a().X0().m0();
    }

    @Override // defpackage.InterfaceC3019b9
    public final InterfaceC3019b9 o() {
        OI0 oi0;
        HI0 hi0S = this.m0.a.s();
        if (hi0S == null || (oi0 = hi0S.l0) == null) {
            return null;
        }
        return oi0.s;
    }

    @Override // defpackage.AbstractC4380gE1
    public final void p0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        H0(j, interfaceC0139Bi0, null);
    }

    @Override // defpackage.InterfaceC3019b9
    public final void r() {
        C8266uk1 c8266uk1V;
        int i;
        this.i0 = true;
        II0 ii0 = this.f0;
        ii0.i();
        OI0 oi0 = this.m0;
        boolean z = oi0.h;
        HI0 hi0 = oi0.a;
        if (z && (i = (c8266uk1V = hi0.v()).Q) > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (hi1.l0.g && hi1.q() == 1) {
                    MI0 mi0 = hi1.l0.s;
                    if (mi0.I0((mi0 != null ? mi0.a0 : null).a)) {
                        HI0.S(hi0, false, 7);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        HR0 hr0 = m().A0;
        if (oi0.i || (!this.X && !hr0.V && oi0.h)) {
            oi0.h = false;
            int i3 = oi0.c;
            oi0.c = 4;
            InterfaceC1443Nw1 interfaceC1443Nw1A = KI0.a(hi0);
            oi0.g(false);
            C2587Yw1 snapshotObserver = ((C6608oa) interfaceC1443Nw1A).getSnapshotObserver();
            C4595h3 c4595h3 = new C4595h3(this, (HA0) hr0, oi0, 21);
            snapshotObserver.getClass();
            if (hi0.Q != null) {
                snapshotObserver.a(hi0, snapshotObserver.h, c4595h3);
            } else {
                snapshotObserver.a(hi0, snapshotObserver.e, c4595h3);
            }
            oi0.c = i3;
            if (oi0.o && hr0.V) {
                requestLayout();
            }
            oi0.i = false;
        }
        if (ii0.d) {
            ii0.e = true;
        }
        if (ii0.b && ii0.f()) {
            ii0.h();
        }
        this.i0 = false;
    }

    @Override // defpackage.InterfaceC3019b9
    public final void requestLayout() {
        this.m0.a.R(false);
    }

    @Override // defpackage.InterfaceC3019b9
    public final boolean s() {
        return this.e0;
    }

    public final void t0() {
        boolean z = this.e0;
        this.e0 = true;
        OI0 oi0 = this.m0;
        if (!z && oi0.g) {
            HI0.S(oi0.a, true, 6);
        }
        C8266uk1 c8266uk1V = oi0.a.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi0 = (HI0) objArr[i2];
                MI0 mi0 = hi0.l0.s;
                if (mi0 == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.".toString());
                }
                if (mi0.V != Integer.MAX_VALUE) {
                    mi0.t0();
                    HI0.V(hi0);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void x0() {
        if (this.e0) {
            int i = 0;
            this.e0 = false;
            C8266uk1 c8266uk1V = this.m0.a.v();
            int i2 = c8266uk1V.Q;
            if (i2 > 0) {
                Object[] objArr = c8266uk1V.O;
                do {
                    ((HI0) objArr[i]).l0.s.x0();
                    i++;
                } while (i < i2);
            }
        }
    }
}
