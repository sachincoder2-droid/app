package defpackage;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class JI0 implements InterfaceC2990b30 {
    public final C4898iA O = new C4898iA();
    public InterfaceC2722a30 P;

    @Override // defpackage.InterfaceC2990b30
    public final void A0(AbstractC9449z92 abstractC9449z92, float f, long j, float f2, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.A0(abstractC9449z92, f, j, f2, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.GY
    public final float B0(float f) {
        return f / this.O.a();
    }

    @Override // defpackage.GY
    public final float C(float f) {
        return this.O.a() * f;
    }

    @Override // defpackage.InterfaceC2990b30
    public final void E(C6613ob c6613ob, long j, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.E(c6613ob, j, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void F(AbstractC8032tt abstractC8032tt, long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.F(abstractC8032tt, j, j2, j3, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void G(long j, float f, long j2, float f2, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.G(j, f, j2, f2, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.InterfaceC2990b30
    public final C7398rW2 H() {
        return this.O.P;
    }

    @Override // defpackage.GY
    public final int K(long j) {
        return this.O.K(j);
    }

    @Override // defpackage.GY
    public final float M(long j) {
        return this.O.M(j);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void N(long j, long j2, long j3, long j4, AbstractC3525d30 abstractC3525d30, float f, C0482Eq c0482Eq, int i) {
        this.O.N(j, j2, j3, j4, abstractC3525d30, f, c0482Eq, i);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void U(InterfaceC0620Fy1 interfaceC0620Fy1, AbstractC8032tt abstractC8032tt, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.U(interfaceC0620Fy1, abstractC8032tt, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.GY
    public final int V(float f) {
        return this.O.V(f);
    }

    @Override // defpackage.GY
    public final float a() {
        return this.O.a();
    }

    public final void b() {
        C4898iA c4898iA = this.O;
        InterfaceC3024bA interfaceC3024bAT = c4898iA.P.t();
        InterfaceC4458gY interfaceC4458gY = this.P;
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) interfaceC4458gY;
        AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai1.O.T;
        if (abstractC2902ai1B != null && (abstractC2902ai1B.R & 4) != 0) {
            while (true) {
                if (abstractC2902ai1B != null) {
                    int i = abstractC2902ai1B.Q;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            abstractC2902ai1B = abstractC2902ai1B.T;
                        }
                    }
                }
                abstractC2902ai1B = null;
                break;
            }
        } else {
            abstractC2902ai1B = null;
            break;
        }
        if (abstractC2902ai1B == null) {
            AbstractC0472En1 abstractC0472En1F = S03.f(interfaceC4458gY, 4);
            if (abstractC0472En1F.Z0() == abstractC2902ai1.O) {
                abstractC0472En1F = abstractC0472En1F.b0;
            }
            abstractC0472En1F.l1(interfaceC3024bAT, (C1091Km0) c4898iA.P.Q);
            return;
        }
        C8266uk1 c8266uk1 = null;
        while (abstractC2902ai1B != null) {
            if (abstractC2902ai1B instanceof InterfaceC2722a30) {
                InterfaceC2722a30 interfaceC2722a30 = (InterfaceC2722a30) abstractC2902ai1B;
                C1091Km0 c1091Km0 = (C1091Km0) c4898iA.P.Q;
                AbstractC0472En1 abstractC0472En1F2 = S03.f(interfaceC2722a30, 4);
                long jD = Mf3.d(abstractC0472En1F2.Q);
                HI0 hi0 = abstractC0472En1F2.Z;
                hi0.getClass();
                ((C6608oa) KI0.a(hi0)).getSharedDrawScope().c(interfaceC3024bAT, jD, abstractC0472En1F2, interfaceC2722a30, c1091Km0);
            } else if ((abstractC2902ai1B.Q & 4) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                int i2 = 0;
                for (AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
                    if ((abstractC2902ai2.Q & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            abstractC2902ai1B = abstractC2902ai2;
                        } else {
                            if (c8266uk1 == null) {
                                c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                            }
                            if (abstractC2902ai1B != null) {
                                c8266uk1.c(abstractC2902ai1B);
                                abstractC2902ai1B = null;
                            }
                            c8266uk1.c(abstractC2902ai2);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            abstractC2902ai1B = S03.b(c8266uk1);
        }
    }

    @Override // defpackage.InterfaceC2990b30
    public final long b0() {
        return this.O.b0();
    }

    public final void c(InterfaceC3024bA interfaceC3024bA, long j, AbstractC0472En1 abstractC0472En1, InterfaceC2722a30 interfaceC2722a30, C1091Km0 c1091Km0) {
        InterfaceC2722a30 interfaceC2722a31 = this.P;
        this.P = interfaceC2722a30;
        EnumC8144uI0 enumC8144uI0 = abstractC0472En1.Z.g0;
        C4898iA c4898iA = this.O;
        GY gyV = c4898iA.P.v();
        C7398rW2 c7398rW2 = c4898iA.P;
        EnumC8144uI0 enumC8144uI0Z = c7398rW2.z();
        InterfaceC3024bA interfaceC3024bAT = c7398rW2.t();
        long jC = c7398rW2.C();
        C1091Km0 c1091Km1 = (C1091Km0) c7398rW2.Q;
        c7398rW2.T(abstractC0472En1);
        c7398rW2.V(enumC8144uI0);
        c7398rW2.S(interfaceC3024bA);
        c7398rW2.W(j);
        c7398rW2.Q = c1091Km0;
        interfaceC3024bA.o();
        try {
            interfaceC2722a30.e(this);
            interfaceC3024bA.k();
            c7398rW2.T(gyV);
            c7398rW2.V(enumC8144uI0Z);
            c7398rW2.S(interfaceC3024bAT);
            c7398rW2.W(jC);
            c7398rW2.Q = c1091Km1;
            this.P = interfaceC2722a31;
        } catch (Throwable th) {
            interfaceC3024bA.k();
            c7398rW2.T(gyV);
            c7398rW2.V(enumC8144uI0Z);
            c7398rW2.S(interfaceC3024bAT);
            c7398rW2.W(jC);
            c7398rW2.Q = c1091Km1;
            throw th;
        }
    }

    @Override // defpackage.InterfaceC2990b30
    public final long d() {
        return this.O.d();
    }

    public final void e(AbstractC8032tt abstractC8032tt, long j, long j2, float f, int i, C1565Pb c1565Pb, float f2, C0482Eq c0482Eq, int i2) {
        C4898iA c4898iA = this.O;
        InterfaceC3024bA interfaceC3024bA = c4898iA.O.c;
        C0734Hb c0734HbA = c4898iA.R;
        if (c0734HbA == null) {
            c0734HbA = AbstractC5808la3.a();
            c0734HbA.q(1);
            c4898iA.R = c0734HbA;
        }
        if (abstractC8032tt != null) {
            abstractC8032tt.a(f2, c4898iA.d(), c0734HbA);
        } else if (((Paint) c0734HbA.b).getAlpha() / 255.0f != f2) {
            c0734HbA.g(f2);
        }
        if (!AbstractC2894ag3.b((C0482Eq) c0734HbA.d, c0482Eq)) {
            c0734HbA.j(c0482Eq);
        }
        if (!We3.h(c0734HbA.a, i2)) {
            c0734HbA.h(i2);
        }
        Paint paint = (Paint) c0734HbA.b;
        if (paint.getStrokeWidth() != f) {
            c0734HbA.p(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) c0734HbA.b).setStrokeMiter(4.0f);
        }
        if (!AbstractC7291r63.a(c0734HbA.d(), i)) {
            c0734HbA.n(i);
        }
        if (!AbstractC7827t63.c(c0734HbA.e(), 0)) {
            c0734HbA.o(0);
        }
        if (!AbstractC2894ag3.b((C1565Pb) c0734HbA.e, c1565Pb)) {
            c0734HbA.l(c1565Pb);
        }
        if (!AbstractC3018b83.b(paint.isFilterBitmap() ? 1 : 0, 1)) {
            c0734HbA.k(1);
        }
        interfaceC3024bA.p(j, j2, c0734HbA);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void g0(long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.g0(j, j2, j3, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.InterfaceC2990b30
    public final EnumC8144uI0 getLayoutDirection() {
        return this.O.O.b;
    }

    @Override // defpackage.GY
    public final long h0(long j) {
        return this.O.h0(j);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void i0(InterfaceC0620Fy1 interfaceC0620Fy1, long j, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.i0(interfaceC0620Fy1, j, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void j0(long j, float f, float f2, long j2, long j3, float f3, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.j0(j, f, f2, j2, j3, f3, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.GY
    public final float l0(long j) {
        return this.O.l0(j);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void n(long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.n(j, j2, j3, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.GY
    public final float p() {
        return this.O.p();
    }

    @Override // defpackage.GY
    public final long r0(float f) {
        return this.O.r0(f);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void v0(AbstractC8032tt abstractC8032tt, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.v0(abstractC8032tt, j, j2, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.GY
    public final long w(float f) {
        return this.O.w(f);
    }

    @Override // defpackage.GY
    public final long x(long j) {
        return this.O.x(j);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void y(long j, long j2, long j3, float f, int i, C1565Pb c1565Pb, float f2, C0482Eq c0482Eq, int i2) {
        this.O.y(j, j2, j3, f, i, c1565Pb, f2, c0482Eq, i2);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void y0(C6613ob c6613ob, long j, long j2, long j3, long j4, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i, int i2) {
        this.O.y0(c6613ob, j, j2, j3, j4, f, abstractC3525d30, c0482Eq, i, i2);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void z(C4006eq2 c4006eq2, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.z(c4006eq2, j, j2, f, abstractC3525d30, c0482Eq, i);
    }

    @Override // defpackage.GY
    public final float z0(int i) {
        return this.O.z0(i);
    }
}
