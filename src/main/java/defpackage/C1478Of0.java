package defpackage;

/* JADX INFO: renamed from: Of0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1478Of0 extends AbstractC5260jY implements InterfaceC6634of0, InterfaceC5941m42, InterfaceC7202qm0, InterfaceC0439Ef0 {
    public EnumC0647Gf0 d0;
    public final C1270Mf0 e0;
    public final C1582Pf0 f0;
    public final C1686Qf0 g0;

    public C1478Of0(C1703Qj1 c1703Qj1) {
        C1270Mf0 c1270Mf0 = new C1270Mf0();
        c1270Mf0.b0 = c1703Qj1;
        Q0(c1270Mf0);
        this.e0 = c1270Mf0;
        C1582Pf0 c1582Pf0 = new C1582Pf0();
        Q0(c1582Pf0);
        this.f0 = c1582Pf0;
        C1686Qf0 c1686Qf0 = new C1686Qf0();
        Q0(c1686Qf0);
        this.g0 = c1686Qf0;
        Q0(new C0751Hf0());
    }

    @Override // defpackage.AbstractC2902ai1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.InterfaceC5941m42
    public final void P(C5137j42 c5137j42) {
        EnumC0647Gf0 enumC0647Gf0 = this.d0;
        boolean z = false;
        if (enumC0647Gf0 != null && enumC0647Gf0.a()) {
            z = true;
        }
        InterfaceC2777aF0[] interfaceC2777aF0Arr = AbstractC8084u42.a;
        C8352v42 c8352v42 = C7548s42.k;
        InterfaceC2777aF0 interfaceC2777aF0 = AbstractC8084u42.a[4];
        c8352v42.a(c5137j42, Boolean.valueOf(z));
        c5137j42.f(AbstractC4871i42.u, new I0(null, new C8864x(this, 24)));
    }

    public final void T0(C1703Qj1 c1703Qj1) {
        C7170qf0 c7170qf0;
        C1270Mf0 c1270Mf0 = this.e0;
        if (AbstractC2894ag3.b(c1270Mf0.b0, c1703Qj1)) {
            return;
        }
        C1703Qj1 c1703Qj2 = c1270Mf0.b0;
        if (c1703Qj2 != null && (c7170qf0 = c1270Mf0.c0) != null) {
            c1703Qj2.b(new C7437rf0(c7170qf0));
        }
        c1270Mf0.c0 = null;
        c1270Mf0.b0 = c1703Qj1;
    }

    @Override // defpackage.InterfaceC6634of0
    public final void Z(EnumC0647Gf0 enumC0647Gf0) {
        C1790Rf0 c1790Rf0Q0;
        if (AbstractC2894ag3.b(this.d0, enumC0647Gf0)) {
            return;
        }
        boolean zA = enumC0647Gf0.a();
        YJ0 yj0 = null;
        if (zA) {
            AbstractC5030if3.f(E0(), null, 0, new C1374Nf0(this, null), 3);
        }
        if (this.a0) {
            AbstractC6820pM.g(this);
        }
        C1270Mf0 c1270Mf0 = this.e0;
        C1703Qj1 c1703Qj1 = c1270Mf0.b0;
        if (c1703Qj1 != null) {
            if (zA) {
                C7170qf0 c7170qf0 = c1270Mf0.c0;
                if (c7170qf0 != null) {
                    c1270Mf0.Q0(c1703Qj1, new C7437rf0(c7170qf0));
                    c1270Mf0.c0 = null;
                }
                C7170qf0 c7170qf1 = new C7170qf0();
                c1270Mf0.Q0(c1703Qj1, c7170qf1);
                c1270Mf0.c0 = c7170qf1;
            } else {
                C7170qf0 c7170qf2 = c1270Mf0.c0;
                if (c7170qf2 != null) {
                    c1270Mf0.Q0(c1703Qj1, new C7437rf0(c7170qf2));
                    c1270Mf0.c0 = null;
                }
            }
        }
        C1686Qf0 c1686Qf0 = this.g0;
        if (zA != c1686Qf0.b0) {
            if (zA) {
                InterfaceC7876tI0 interfaceC7876tI0 = c1686Qf0.c0;
                if (interfaceC7876tI0 != null && interfaceC7876tI0.J() && (c1790Rf0Q0 = c1686Qf0.Q0()) != null) {
                    c1790Rf0Q0.Q0(c1686Qf0.c0);
                }
            } else {
                C1790Rf0 c1790Rf0Q1 = c1686Qf0.Q0();
                if (c1790Rf0Q1 != null) {
                    c1790Rf0Q1.Q0(null);
                }
            }
            c1686Qf0.b0 = zA;
        }
        C1582Pf0 c1582Pf0 = this.f0;
        if (zA) {
            c1582Pf0.getClass();
            C5766lQ1 c5766lQ1 = new C5766lQ1();
            N73.c(c1582Pf0, new C1458Oa0(2, c5766lQ1, c1582Pf0));
            YJ0 yj1 = (YJ0) c5766lQ1.O;
            if (yj1 != null) {
                yj1.b();
                yj0 = yj1;
            }
            c1582Pf0.b0 = yj0;
        } else {
            YJ0 yj2 = c1582Pf0.b0;
            if (yj2 != null) {
                yj2.c();
            }
            c1582Pf0.b0 = null;
        }
        c1582Pf0.c0 = zA;
        this.d0 = enumC0647Gf0;
    }

    @Override // defpackage.InterfaceC7202qm0
    public final void v(AbstractC0472En1 abstractC0472En1) {
        this.g0.v(abstractC0472En1);
    }
}
