package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: Yc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2507Yc1 {
    public final HI0 a;
    public boolean c;
    public boolean d;
    public C5772lS i;
    public final C7131qW2 b = new C7131qW2(5);
    public final YJ1 e = new YJ1(13);
    public final C8266uk1 f = new C8266uk1(new HI0[16]);
    public final long g = 1;
    public final C8266uk1 h = new C8266uk1(new C2403Xc1[16]);

    public C2507Yc1(HI0 hi0) {
        this.a = hi0;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public static boolean b(HI0 hi0, C5772lS c5772lS) {
        boolean zI0;
        HI0 hi1 = hi0.Q;
        if (hi1 == null) {
            return false;
        }
        OI0 oi0 = hi0.l0;
        if (c5772lS == null) {
            MI0 mi0 = oi0.s;
            C5772lS c5772lS2 = mi0 != null ? mi0.a0 : null;
            if (c5772lS2 == null || hi1 == null) {
                zI0 = false;
            } else {
                zI0 = mi0.I0(c5772lS2.a);
            }
        } else if (hi1 != null) {
            zI0 = oi0.s.I0(c5772lS.a);
        } else {
            zI0 = false;
        }
        HI0 hi0S = hi0.s();
        if (zI0 && hi0S != null) {
            if (hi0S.Q == null) {
                HI0.U(hi0S, false, 3);
            } else if (hi0.q() == 1) {
                HI0.S(hi0S, false, 3);
            } else if (hi0.q() == 2) {
                hi0S.R(false);
            }
        }
        return zI0;
    }

    public static boolean c(HI0 hi0, C5772lS c5772lS) {
        boolean zM = c5772lS != null ? hi0.M(c5772lS) : HI0.N(hi0);
        HI0 hi0S = hi0.s();
        if (zM && hi0S != null) {
            int i = hi0.l0.r.Y;
            if (i == 1) {
                HI0.U(hi0S, false, 3);
            } else if (i == 2) {
                hi0S.T(false);
            }
        }
        return zM;
    }

    public static boolean h(HI0 hi0) {
        return hi0.l0.d && i(hi0);
    }

    public static boolean i(HI0 hi0) {
        NI0 ni0 = hi0.l0.r;
        return ni0.Y == 1 || ni0.i0.f();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z) {
        Object[] objArr;
        YJ1 yj1 = this.e;
        if (z) {
            C8266uk1 c8266uk1 = (C8266uk1) yj1.P;
            c8266uk1.h();
            HI0 hi0 = this.a;
            c8266uk1.c(hi0);
            hi0.t0 = true;
        }
        C8751wa c8751wa = C8751wa.f;
        C8266uk1 c8266uk2 = (C8266uk1) yj1.P;
        Arrays.sort(c8266uk2.O, 0, c8266uk2.Q, c8751wa);
        int i = c8266uk2.Q;
        HI0[] hi0Arr = (HI0[]) yj1.Q;
        if (hi0Arr != null) {
            int length = hi0Arr.length;
            objArr = hi0Arr;
            if (length < i) {
                objArr = new HI0[Math.max(16, i)];
            }
        } else {
            objArr = new HI0[Math.max(16, i)];
        }
        yj1.Q = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c8266uk2.O[i2];
        }
        c8266uk2.h();
        for (int i3 = i - 1; -1 < i3; i3--) {
            HI0 hi1 = objArr[i3];
            if (hi1.t0) {
                YJ1.i(hi1);
            }
        }
        yj1.Q = objArr;
    }

    public final void d() {
        C8266uk1 c8266uk1 = this.h;
        if (c8266uk1.m()) {
            int i = c8266uk1.Q;
            if (i > 0) {
                Object[] objArr = c8266uk1.O;
                int i2 = 0;
                do {
                    C2403Xc1 c2403Xc1 = (C2403Xc1) objArr[i2];
                    if (c2403Xc1.a.E()) {
                        boolean z = c2403Xc1.b;
                        boolean z2 = c2403Xc1.c;
                        HI0 hi0 = c2403Xc1.a;
                        if (z) {
                            HI0.S(hi0, z2, 2);
                        } else {
                            HI0.U(hi0, z2, 2);
                        }
                    }
                    i2++;
                } while (i2 < i);
            }
            c8266uk1.h();
        }
    }

    public final void e(HI0 hi0) {
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (AbstractC2894ag3.b(hi1.G(), Boolean.TRUE) && !hi1.u0) {
                    if (this.b.h(hi1, true)) {
                        hi1.H();
                    }
                    e(hi1);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void f(HI0 hi0, boolean z) {
        C7131qW2 c7131qW2 = this.b;
        if (((C3582dF2) ((C7416rb) (z ? c7131qW2.P : c7131qW2.Q)).R).isEmpty()) {
            return;
        }
        if (!this.c) {
            Cf3.d("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (!(z ? hi0.l0.g : hi0.l0.d)) {
            g(hi0, z);
        } else {
            Cf3.c("node not yet measured");
            throw null;
        }
    }

    public final void g(HI0 hi0, boolean z) {
        MI0 mi0;
        II0 ii0;
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        C7131qW2 c7131qW2 = this.b;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if ((!z && i(hi1)) || (z && (hi1.q() == 1 || ((mi0 = hi1.l0.s) != null && (ii0 = mi0.f0) != null && ii0.f())))) {
                    boolean zC = Vg3.c(hi1);
                    OI0 oi0 = hi1.l0;
                    if (zC && !z) {
                        if (oi0.g && c7131qW2.h(hi1, true)) {
                            m(hi1, true, false);
                        } else {
                            f(hi1, true);
                        }
                    }
                    if ((z ? oi0.g : oi0.d) && c7131qW2.h(hi1, z)) {
                        m(hi1, z, false);
                    }
                    if (!(z ? oi0.g : oi0.d)) {
                        g(hi1, z);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        OI0 oi1 = hi0.l0;
        if ((z ? oi1.g : oi1.d) && c7131qW2.h(hi0, z)) {
            m(hi0, z, false);
        }
    }

    public final boolean j(C5536ka c5536ka) {
        boolean z;
        HI0 hi0;
        C7131qW2 c7131qW2 = this.b;
        HI0 hi1 = this.a;
        if (!hi1.E()) {
            Cf3.c("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!hi1.F()) {
            Cf3.c("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.c)) {
            Cf3.c("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i = 0;
        if (this.i != null) {
            this.c = true;
            this.d = true;
            try {
                if (c7131qW2.o()) {
                    z = false;
                    while (true) {
                        boolean zO = c7131qW2.o();
                        C7416rb c7416rb = (C7416rb) c7131qW2.P;
                        if (!zO) {
                            break;
                        }
                        boolean z2 = !((C3582dF2) c7416rb.R).isEmpty();
                        if (z2) {
                            hi0 = (HI0) ((C3582dF2) c7416rb.R).first();
                        } else {
                            c7416rb = (C7416rb) c7131qW2.Q;
                            hi0 = (HI0) ((C3582dF2) c7416rb.R).first();
                        }
                        c7416rb.y(hi0);
                        boolean zM = m(hi0, z2, true);
                        if (hi0 == hi1 && zM) {
                            z = true;
                        }
                    }
                    if (c5536ka != null) {
                        c5536ka.a();
                    }
                } else {
                    z = false;
                }
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        } else {
            z = false;
        }
        C8266uk1 c8266uk1 = this.f;
        int i2 = c8266uk1.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk1.O;
            do {
                ((HI0) objArr[i]).K();
                i++;
            } while (i < i2);
        }
        c8266uk1.h();
        return z;
    }

    public final void k(HI0 hi0, long j) {
        if (hi0.u0) {
            return;
        }
        HI0 hi1 = this.a;
        if (!(!hi0.equals(hi1))) {
            Cf3.c("measureAndLayout called on root");
            throw null;
        }
        if (!hi1.E()) {
            Cf3.c("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!hi1.F()) {
            Cf3.c("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (!(!this.c)) {
            Cf3.c("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i = 0;
        if (this.i != null) {
            this.c = true;
            this.d = false;
            try {
                C7131qW2 c7131qW2 = this.b;
                ((C7416rb) c7131qW2.P).y(hi0);
                ((C7416rb) c7131qW2.Q).y(hi0);
                boolean zB = b(hi0, new C5772lS(j));
                OI0 oi0 = hi0.l0;
                if ((zB || oi0.h) && AbstractC2894ag3.b(hi0.G(), Boolean.TRUE)) {
                    hi0.H();
                }
                e(hi0);
                c(hi0, new C5772lS(j));
                if (oi0.e && hi0.F()) {
                    hi0.Q();
                    ((C8266uk1) this.e.P).c(hi0);
                    hi0.t0 = true;
                }
                d();
                this.c = false;
                this.d = false;
            } catch (Throwable th) {
                this.c = false;
                this.d = false;
                throw th;
            }
        }
        C8266uk1 c8266uk1 = this.f;
        int i2 = c8266uk1.Q;
        if (i2 > 0) {
            Object[] objArr = c8266uk1.O;
            do {
                ((HI0) objArr[i]).K();
                i++;
            } while (i < i2);
        }
        c8266uk1.h();
    }

    public final void l() {
        C7131qW2 c7131qW2 = this.b;
        if (c7131qW2.o()) {
            HI0 hi0 = this.a;
            if (!hi0.E()) {
                Cf3.c("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!hi0.F()) {
                Cf3.c("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (!(!this.c)) {
                Cf3.c("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.i != null) {
                this.c = true;
                this.d = false;
                try {
                    if (!((C3582dF2) ((C7416rb) c7131qW2.P).R).isEmpty()) {
                        if (hi0.Q != null) {
                            o(hi0, true);
                        } else {
                            n(hi0);
                        }
                    }
                    o(hi0, false);
                } finally {
                    this.c = false;
                    this.d = false;
                }
            }
        }
    }

    public final boolean m(HI0 hi0, boolean z, boolean z2) {
        AbstractC4112fE1 placementScope;
        IA0 ia0;
        HI0 hi0S;
        MI0 mi0;
        II0 ii0;
        MI0 mi1;
        II0 ii1;
        boolean zB = false;
        if (hi0.u0) {
            return false;
        }
        boolean zF = hi0.F();
        OI0 oi0 = hi0.l0;
        if (zF || oi0.r.h0 || h(hi0) || AbstractC2894ag3.b(hi0.G(), Boolean.TRUE) || ((oi0.g && (hi0.q() == 1 || ((mi1 = oi0.s) != null && (ii1 = mi1.f0) != null && ii1.f()))) || oi0.r.i0.f() || ((mi0 = oi0.s) != null && (ii0 = mi0.f0) != null && ii0.f()))) {
            HI0 hi1 = this.a;
            C5772lS c5772lS = hi0 == hi1 ? this.i : null;
            if (z) {
                zB = oi0.g ? b(hi0, c5772lS) : false;
                if (z2 && ((zB || oi0.h) && AbstractC2894ag3.b(hi0.G(), Boolean.TRUE))) {
                    hi0.H();
                }
            } else {
                boolean zC = oi0.d ? c(hi0, c5772lS) : false;
                if (z2 && oi0.e && (hi0 == hi1 || ((hi0S = hi0.s()) != null && hi0S.F() && oi0.r.h0))) {
                    if (hi0 == hi1) {
                        if (hi0.v0 == 3) {
                            hi0.g();
                        }
                        HI0 hi0S2 = hi0.s();
                        if (hi0S2 == null || (ia0 = (IA0) hi0S2.k0.c) == null || (placementScope = ia0.W) == null) {
                            placementScope = ((C6608oa) KI0.a(hi0)).getPlacementScope();
                        }
                        AbstractC4112fE1.f(placementScope, oi0.r, 0, 0);
                    } else {
                        hi0.Q();
                    }
                    ((C8266uk1) this.e.P).c(hi0);
                    hi0.t0 = true;
                }
                zB = zC;
            }
            d();
        }
        return zB;
    }

    public final void n(HI0 hi0) {
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (i(hi1)) {
                    if (Vg3.c(hi1)) {
                        o(hi1, true);
                    } else {
                        n(hi1);
                    }
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void o(HI0 hi0, boolean z) {
        if (hi0.u0) {
            return;
        }
        C5772lS c5772lS = hi0 == this.a ? this.i : null;
        if (z) {
            b(hi0, c5772lS);
        } else {
            c(hi0, c5772lS);
        }
    }

    public final boolean p(HI0 hi0, boolean z) {
        int iC = AbstractC0094Ax.C(hi0.l0.c);
        if (iC == 0 || iC == 1) {
            return false;
        }
        if (iC == 2 || iC == 3) {
            this.h.c(new C2403Xc1(hi0, false, z));
            return false;
        }
        if (iC != 4) {
            throw new C6288nN();
        }
        OI0 oi0 = hi0.l0;
        if (oi0.d && !z) {
            return false;
        }
        oi0.d = true;
        if (hi0.u0) {
            return false;
        }
        if (!hi0.F() && !h(hi0)) {
            return false;
        }
        HI0 hi0S = hi0.s();
        if (hi0S == null || !hi0S.l0.d) {
            this.b.b(hi0, false);
        }
        return !this.d;
    }

    public final void q(long j) {
        C5772lS c5772lS = this.i;
        if (c5772lS == null ? false : C5772lS.c(c5772lS.a, j)) {
            return;
        }
        if (!(!this.c)) {
            Cf3.c("updateRootConstraints called while measuring");
            throw null;
        }
        this.i = new C5772lS(j);
        HI0 hi0 = this.a;
        HI0 hi1 = hi0.Q;
        OI0 oi0 = hi0.l0;
        if (hi1 != null) {
            oi0.g = true;
        }
        oi0.d = true;
        this.b.b(hi0, hi1 != null);
    }
}
