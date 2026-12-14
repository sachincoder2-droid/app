package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DI0 extends AbstractC0472En1 {
    public static final C0734Hb C0;
    public HR0 A0;
    public C5576ki B0;
    public BI0 z0;

    static {
        C0734Hb c0734HbA = AbstractC5808la3.a();
        int i = C8427vM.i;
        c0734HbA.i(C8427vM.f);
        c0734HbA.p(1.0f);
        c0734HbA.q(1);
        C0 = c0734HbA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DI0(HI0 hi0, BI0 bi0) {
        super(hi0);
        this.z0 = bi0;
        this.A0 = hi0.Q != null ? new CI0(this) : null;
        if ((((AbstractC2902ai1) bi0).O.Q & 512) == 0) {
            this.B0 = null;
        } else {
            AbstractC0707Gu0.o(bi0);
            throw null;
        }
    }

    @Override // defpackage.AbstractC0472En1
    public final void U0() {
        if (this.A0 == null) {
            this.A0 = new CI0(this);
        }
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int X(int i) {
        if (this.B0 == null) {
            return this.z0.c(this, this.b0, i);
        }
        throw null;
    }

    @Override // defpackage.AbstractC0472En1
    public final HR0 X0() {
        return this.A0;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int Z(int i) {
        if (this.B0 == null) {
            return this.z0.b(this, this.b0, i);
        }
        throw null;
    }

    @Override // defpackage.AbstractC0472En1
    public final AbstractC2902ai1 Z0() {
        return ((AbstractC2902ai1) this.z0).O;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int a0(int i) {
        if (this.B0 == null) {
            return this.z0.g(this, this.b0, i);
        }
        throw null;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final AbstractC4380gE1 b(long j) {
        s0(j);
        C5576ki c5576ki = this.B0;
        if (c5576ki == null) {
            p1(this.z0.h(this, this.b0, j));
            j1();
            return this;
        }
        InterfaceC2877ad1 interfaceC2877ad1I0 = c5576ki.O.A0.I0();
        interfaceC2877ad1I0.b();
        interfaceC2877ad1I0.a();
        throw null;
    }

    @Override // defpackage.InterfaceC2299Wc1
    public final int e(int i) {
        if (this.B0 == null) {
            return this.z0.i(this, this.b0, i);
        }
        throw null;
    }

    @Override // defpackage.AbstractC0472En1
    public final void l1(InterfaceC3024bA interfaceC3024bA, C1091Km0 c1091Km0) {
        this.b0.R0(interfaceC3024bA, c1091Km0);
        if (((C6608oa) KI0.a(this.Z)).getShowLayoutBounds()) {
            S0(interfaceC3024bA, C0);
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
        if (this.B0 != null) {
            throw null;
        }
        I0().d();
        this.b0.a0 = false;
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
        if (this.B0 != null) {
            throw null;
        }
        I0().d();
        this.b0.a0 = false;
    }

    @Override // defpackage.FR0
    public final int t0(C4012es0 c4012es0) {
        HR0 hr0 = this.A0;
        if (hr0 == null) {
            return Tg3.d(this, c4012es0);
        }
        Integer num = (Integer) hr0.e0.get(c4012es0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(BI0 bi0) {
        if (!AbstractC2894ag3.b(bi0, this.z0)) {
            if ((((AbstractC2902ai1) bi0).O.Q & 512) != 0) {
                AbstractC9355yo2.m(bi0);
                C5576ki c5576ki = this.B0;
                if (c5576ki != null) {
                    AbstractC9355yo2.m(bi0);
                } else {
                    AbstractC9355yo2.m(bi0);
                    c5576ki = new C5576ki(this);
                }
                this.B0 = c5576ki;
            } else {
                this.B0 = null;
            }
        }
        this.z0 = bi0;
    }
}
