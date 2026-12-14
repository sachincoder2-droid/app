package defpackage;

/* JADX INFO: renamed from: so, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7744so extends AbstractC2902ai1 implements InterfaceC2722a30, InterfaceC0376Dp1 {
    public long b0;
    public AbstractC8032tt c0;
    public float d0;
    public E92 e0;
    public long f0;
    public EnumC8144uI0 g0;
    public AbstractC2959aw1 h0;
    public E92 i0;

    @Override // defpackage.InterfaceC0376Dp1
    public final void O() {
        this.f0 = 9205357640488583168L;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        B53.a(this);
    }

    @Override // defpackage.InterfaceC2722a30
    public final void e(JI0 ji0) {
        InterfaceC0620Fy1 interfaceC0620Fy1;
        if (this.e0 == AbstractC5416k63.a) {
            if (!C8427vM.c(this.b0, C8427vM.h)) {
                InterfaceC2990b30.e0(ji0, this.b0, 0L, 0L, 0.0f, null, 126);
            }
            AbstractC8032tt abstractC8032tt = this.c0;
            if (abstractC8032tt != null) {
                InterfaceC2990b30.u0(ji0, abstractC8032tt, 0L, 0L, this.d0, null, 118);
            }
        } else {
            C5766lQ1 c5766lQ1 = new C5766lQ1();
            if (C2088Ub2.a(ji0.O.d(), this.f0) && ji0.getLayoutDirection() == this.g0 && AbstractC2894ag3.b(this.i0, this.e0)) {
                c5766lQ1.O = this.h0;
            } else {
                N73.c(this, new C4595h3(c5766lQ1, this, ji0, 5));
            }
            this.h0 = (AbstractC2959aw1) c5766lQ1.O;
            this.f0 = ji0.O.d();
            this.g0 = ji0.getLayoutDirection();
            this.i0 = this.e0;
            AbstractC2959aw1 abstractC2959aw1 = (AbstractC2959aw1) c5766lQ1.O;
            if (!C8427vM.c(this.b0, C8427vM.h)) {
                AbstractC3934ea3.b(ji0, abstractC2959aw1, this.b0);
            }
            AbstractC8032tt abstractC8032tt2 = this.c0;
            if (abstractC8032tt2 != null) {
                float f = this.d0;
                C6892pd0 c6892pd0 = C6892pd0.a;
                if (abstractC2959aw1 instanceof C2583Yv1) {
                    C6298nP1 c6298nP1 = ((C2583Yv1) abstractC2959aw1).a;
                    ji0.v0(abstractC8032tt2, R73.a(c6298nP1.a, c6298nP1.b), AbstractC4986iW.a(c6298nP1.g(), c6298nP1.d()), f, c6892pd0, null, 3);
                } else {
                    if (abstractC2959aw1 instanceof C2687Zv1) {
                        C2687Zv1 c2687Zv1 = (C2687Zv1) abstractC2959aw1;
                        interfaceC0620Fy1 = c2687Zv1.b;
                        if (interfaceC0620Fy1 == null) {
                            PW1 pw1 = c2687Zv1.a;
                            float fB = LU.b(pw1.h);
                            ji0.F(abstractC8032tt2, R73.a(pw1.a, pw1.b), AbstractC4986iW.a(pw1.b(), pw1.a()), AbstractC6923pj1.a(fB, fB), f, c6892pd0, null, 3);
                        }
                    } else {
                        if (!(abstractC2959aw1 instanceof C2479Xv1)) {
                            throw new C6288nN();
                        }
                        interfaceC0620Fy1 = ((C2479Xv1) abstractC2959aw1).a;
                    }
                    ji0.U(interfaceC0620Fy1, abstractC8032tt2, f, c6892pd0, null, 3);
                }
            }
        }
        ji0.b();
    }
}
