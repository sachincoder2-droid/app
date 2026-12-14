package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IA0 extends AbstractC0472En1 {
    public static final C0734Hb B0;
    public HR0 A0;
    public final C2568Yr2 z0;

    static {
        C0734Hb c0734HbA = AbstractC5808la3.a();
        int i = C8427vM.i;
        c0734HbA.i(C8427vM.e);
        c0734HbA.p(1.0f);
        c0734HbA.q(1);
        B0 = c0734HbA;
    }

    public IA0(HI0 hi0) {
        super(hi0);
        C2568Yr2 c2568Yr2 = new C2568Yr2();
        c2568Yr2.R = 0;
        this.z0 = c2568Yr2;
        c2568Yr2.V = this;
        this.A0 = hi0.Q != null ? new HA0(this) : null;
    }

    @Override // defpackage.AbstractC0472En1
    public final void U0() {
        if (this.A0 == null) {
            this.A0 = new HA0(this);
        }
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        AW2 aw2R = this.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.i((AbstractC0472En1) hi0.k0.d, hi0.m(), i);
    }

    @Override // defpackage.AbstractC0472En1
    public final HR0 X0() {
        return this.A0;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        AW2 aw2R = this.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.b((AbstractC0472En1) hi0.k0.d, hi0.m(), i);
    }

    @Override // defpackage.AbstractC0472En1
    public final AbstractC2902ai1 Z0() {
        return this.z0;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        AW2 aw2R = this.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.g((AbstractC0472En1) hi0.k0.d, hi0.m(), i);
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        s0(j);
        HI0 hi0 = this.Z;
        C8266uk1 c8266uk1V = hi0.v();
        int i = c8266uk1V.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1V.O;
            int i2 = 0;
            do {
                ((HI0) objArr[i2]).l0.r.Y = 3;
                i2++;
            } while (i2 < i);
        }
        p1(hi0.d0.f(this, hi0.m(), j));
        j1();
        return this;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        AW2 aw2R = this.Z.r();
        InterfaceC2611Zc1 interfaceC2611Zc1J = aw2R.j();
        HI0 hi0 = (HI0) aw2R.P;
        return interfaceC2611Zc1J.a((AbstractC0472En1) hi0.k0.d, hi0.m(), i);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    @Override // defpackage.AbstractC0472En1
    public final void e1(InterfaceC0160Bn1 interfaceC0160Bn1, long j, C2250Vq0 c2250Vq0, boolean z, boolean z2) {
        boolean z3;
        InterfaceC1339Mw1 interfaceC1339Mw1;
        HI0 hi0 = this.Z;
        boolean z4 = false;
        if (interfaceC0160Bn1.g(hi0)) {
            if (R73.f(j) && ((interfaceC1339Mw1 = this.s0) == null || !this.e0 || interfaceC1339Mw1.l(j))) {
                z3 = z2;
            } else {
                if (z) {
                    float fQ0 = Q0(j, Y0());
                    if (!Float.isInfinite(fQ0) && !Float.isNaN(fQ0)) {
                        z3 = false;
                    }
                }
                z3 = z2;
            }
            z4 = true;
        } else {
            z3 = z2;
        }
        if (z4) {
            int i = c2250Vq0.Q;
            C8266uk1 c8266uk1U = hi0.u();
            int i2 = c8266uk1U.Q;
            if (i2 > 0) {
                Object[] objArr = c8266uk1U.O;
                int i3 = i2 - 1;
                do {
                    HI0 hi1 = (HI0) objArr[i3];
                    if (hi1.F()) {
                        interfaceC0160Bn1.a(hi1, j, c2250Vq0, z, z3);
                        long jD = c2250Vq0.d();
                        if (Float.intBitsToFloat((int) (jD >> 32)) < 0.0f && ((int) (jD & 4294967295L)) != 0) {
                            if (!c2250Vq0.S) {
                                break;
                            }
                            c2250Vq0.Q = c2250Vq0.R - 1;
                            i3--;
                        } else {
                            i3--;
                        }
                    } else {
                        i3--;
                    }
                } while (i3 >= 0);
            }
            c2250Vq0.Q = i;
        }
    }

    @Override // defpackage.AbstractC0472En1
    public final void l1(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        HI0 hi0 = this.Z;
        InterfaceC1443Nw1 interfaceC1443Nw1A = KI0.a(hi0);
        C8266uk1 c8266uk1U = hi0.u();
        int i = c8266uk1U.Q;
        if (i > 0) {
            Object[] objArr = c8266uk1U.O;
            int i2 = 0;
            do {
                HI0 hi1 = (HI0) objArr[i2];
                if (hi1.F()) {
                    hi1.j(interfaceC3024bA, c1091Km0);
                }
                i2++;
            } while (i2 < i);
        }
        if (((C6608oa) interfaceC1443Nw1A).getShowLayoutBounds()) {
            S0(interfaceC3024bA, B0);
        }
    }

    @Override // defpackage.AbstractC0472En1
    public final void m1(long j, float f, C1091Km0 c1091Km0) {
        if (this.a0) {
            n1(X0().a0, f, null, c1091Km0);
        } else {
            n1(j, f, null, c1091Km0);
        }
        if (this.U) {
            return;
        }
        k1();
        this.Z.l0.r.H0();
    }

    @Override // defpackage.AbstractC4380gE1
    public final void p0(long j, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (this.a0) {
            n1(X0().a0, f, interfaceC0139Bi0, null);
        } else {
            n1(j, f, interfaceC0139Bi0, null);
        }
        if (this.U) {
            return;
        }
        k1();
        this.Z.l0.r.H0();
    }

    @Override // defpackage.FR0
    public final int t0(C4012es0 c4012es0) {
        HR0 hr0 = this.A0;
        if (hr0 != null) {
            return hr0.t0(c4012es0);
        }
        NI0 ni0 = this.Z.l0.r;
        boolean z = ni0.Z;
        II0 ii0 = ni0.i0;
        if (!z) {
            OI0 oi0 = ni0.v0;
            if (oi0.c == 1) {
                ii0.f = true;
                if (ii0.b) {
                    oi0.e = true;
                    oi0.f = true;
                }
            } else {
                ii0.g = true;
            }
        }
        ni0.m().V = true;
        ni0.r();
        ni0.m().V = false;
        Integer num = (Integer) ii0.i.get(c4012es0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
