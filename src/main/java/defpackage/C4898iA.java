package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: iA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4898iA implements InterfaceC2990b30 {
    public final C4630hA O;
    public final C7398rW2 P;
    public C0734Hb Q;
    public C0734Hb R;

    public C4898iA() {
        HY hy = AbstractC9137y03.a;
        EnumC8144uI0 enumC8144uI0 = EnumC8144uI0.O;
        N50 n50 = new N50();
        C4630hA c4630hA = new C4630hA();
        c4630hA.a = hy;
        c4630hA.b = enumC8144uI0;
        c4630hA.c = n50;
        c4630hA.d = 0L;
        this.O = c4630hA;
        this.P = new C7398rW2(this);
    }

    public static C0734Hb b(C4898iA c4898iA, long j, AbstractC3525d30 abstractC3525d30, float f, C0482Eq c0482Eq, int i) {
        C0734Hb c0734HbE = c4898iA.e(abstractC3525d30);
        if (f != 1.0f) {
            j = C8427vM.b(C8427vM.d(j) * f, j);
        }
        if (!C8427vM.c(Qh3.b(((Paint) c0734HbE.b).getColor()), j)) {
            c0734HbE.i(j);
        }
        if (((Shader) c0734HbE.c) != null) {
            c0734HbE.m(null);
        }
        if (!AbstractC2894ag3.b((C0482Eq) c0734HbE.d, c0482Eq)) {
            c0734HbE.j(c0482Eq);
        }
        if (!We3.h(c0734HbE.a, i)) {
            c0734HbE.h(i);
        }
        if (!AbstractC3018b83.b(((Paint) c0734HbE.b).isFilterBitmap() ? 1 : 0, 1)) {
            c0734HbE.k(1);
        }
        return c0734HbE;
    }

    @Override // defpackage.InterfaceC2990b30
    public final void A0(AbstractC9449z92 abstractC9449z92, float f, long j, float f2, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.c(f, j, c(abstractC9449z92, abstractC3525d30, f2, c0482Eq, i, 1));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void E(C6613ob c6613ob, long j, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.g(c6613ob, j, c(null, abstractC3525d30, f, c0482Eq, i, 1));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void F(AbstractC8032tt abstractC8032tt, long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.l(C1935Sp1.e(j), C1935Sp1.f(j), C2088Ub2.d(j2) + C1935Sp1.e(j), C2088Ub2.b(j2) + C1935Sp1.f(j), LU.b(j3), LU.c(j3), c(abstractC8032tt, abstractC3525d30, f, c0482Eq, i, 1));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void G(long j, float f, long j2, float f2, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.c(f, j2, b(this, j, abstractC3525d30, f2, c0482Eq, i));
    }

    @Override // defpackage.InterfaceC2990b30
    public final C7398rW2 H() {
        return this.P;
    }

    @Override // defpackage.InterfaceC2990b30
    public final void N(long j, long j2, long j3, long j4, AbstractC3525d30 abstractC3525d30, float f, C0482Eq c0482Eq, int i) {
        this.O.c.l(C1935Sp1.e(j2), C1935Sp1.f(j2), C2088Ub2.d(j3) + C1935Sp1.e(j2), C2088Ub2.b(j3) + C1935Sp1.f(j2), LU.b(j4), LU.c(j4), b(this, j, abstractC3525d30, f, c0482Eq, i));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void U(InterfaceC0620Fy1 interfaceC0620Fy1, AbstractC8032tt abstractC8032tt, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.i(interfaceC0620Fy1, c(abstractC8032tt, abstractC3525d30, f, c0482Eq, i, 1));
    }

    @Override // defpackage.GY
    public final float a() {
        return this.O.a.a();
    }

    public final C0734Hb c(AbstractC8032tt abstractC8032tt, AbstractC3525d30 abstractC3525d30, float f, C0482Eq c0482Eq, int i, int i2) {
        C0734Hb c0734HbE = e(abstractC3525d30);
        if (abstractC8032tt != null) {
            abstractC8032tt.a(f, d(), c0734HbE);
        } else {
            if (((Shader) c0734HbE.c) != null) {
                c0734HbE.m(null);
            }
            long jB = Qh3.b(((Paint) c0734HbE.b).getColor());
            long j = C8427vM.b;
            if (!C8427vM.c(jB, j)) {
                c0734HbE.i(j);
            }
            if (((Paint) c0734HbE.b).getAlpha() / 255.0f != f) {
                c0734HbE.g(f);
            }
        }
        if (!AbstractC2894ag3.b((C0482Eq) c0734HbE.d, c0482Eq)) {
            c0734HbE.j(c0482Eq);
        }
        if (!We3.h(c0734HbE.a, i)) {
            c0734HbE.h(i);
        }
        if (!AbstractC3018b83.b(((Paint) c0734HbE.b).isFilterBitmap() ? 1 : 0, i2)) {
            c0734HbE.k(i2);
        }
        return c0734HbE;
    }

    public final C0734Hb e(AbstractC3525d30 abstractC3525d30) {
        if (AbstractC2894ag3.b(abstractC3525d30, C6892pd0.a)) {
            C0734Hb c0734Hb = this.Q;
            if (c0734Hb != null) {
                return c0734Hb;
            }
            C0734Hb c0734HbA = AbstractC5808la3.a();
            c0734HbA.q(0);
            this.Q = c0734HbA;
            return c0734HbA;
        }
        if (!(abstractC3525d30 instanceof C8279un2)) {
            throw new C6288nN();
        }
        C0734Hb c0734HbA2 = this.R;
        if (c0734HbA2 == null) {
            c0734HbA2 = AbstractC5808la3.a();
            c0734HbA2.q(1);
            this.R = c0734HbA2;
        }
        Paint paint = (Paint) c0734HbA2.b;
        float strokeWidth = paint.getStrokeWidth();
        C8279un2 c8279un2 = (C8279un2) abstractC3525d30;
        float f = c8279un2.a;
        if (strokeWidth != f) {
            c0734HbA2.p(f);
        }
        int iD = c0734HbA2.d();
        int i = c8279un2.c;
        if (!AbstractC7291r63.a(iD, i)) {
            c0734HbA2.n(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = c8279un2.b;
        if (strokeMiter != f2) {
            ((Paint) c0734HbA2.b).setStrokeMiter(f2);
        }
        int iE = c0734HbA2.e();
        int i2 = c8279un2.d;
        if (!AbstractC7827t63.c(iE, i2)) {
            c0734HbA2.o(i2);
        }
        C1565Pb c1565Pb = (C1565Pb) c0734HbA2.e;
        C1565Pb c1565Pb2 = c8279un2.e;
        if (!AbstractC2894ag3.b(c1565Pb, c1565Pb2)) {
            c0734HbA2.l(c1565Pb2);
        }
        return c0734HbA2;
    }

    @Override // defpackage.InterfaceC2990b30
    public final void g0(long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.s(C1935Sp1.e(j2), C1935Sp1.f(j2), C2088Ub2.d(j3) + C1935Sp1.e(j2), C2088Ub2.b(j3) + C1935Sp1.f(j2), b(this, j, abstractC3525d30, f, c0482Eq, i));
    }

    @Override // defpackage.InterfaceC2990b30
    public final EnumC8144uI0 getLayoutDirection() {
        return this.O.b;
    }

    @Override // defpackage.InterfaceC2990b30
    public final void i0(InterfaceC0620Fy1 interfaceC0620Fy1, long j, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.i(interfaceC0620Fy1, b(this, j, abstractC3525d30, f, c0482Eq, i));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void j0(long j, float f, float f2, long j2, long j3, float f3, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.v(C1935Sp1.e(j2), C1935Sp1.f(j2), C2088Ub2.d(j3) + C1935Sp1.e(j2), C2088Ub2.b(j3) + C1935Sp1.f(j2), f, f2, b(this, j, abstractC3525d30, f3, c0482Eq, i));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void n(long j, long j2, long j3, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.j(C1935Sp1.e(j2), C1935Sp1.f(j2), C2088Ub2.d(j3) + C1935Sp1.e(j2), C2088Ub2.b(j3) + C1935Sp1.f(j2), b(this, j, abstractC3525d30, f, c0482Eq, i));
    }

    @Override // defpackage.GY
    public final float p() {
        return this.O.a.p();
    }

    @Override // defpackage.InterfaceC2990b30
    public final void v0(AbstractC8032tt abstractC8032tt, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.s(C1935Sp1.e(j), C1935Sp1.f(j), C2088Ub2.d(j2) + C1935Sp1.e(j), C2088Ub2.b(j2) + C1935Sp1.f(j), c(abstractC8032tt, abstractC3525d30, f, c0482Eq, i, 1));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void y(long j, long j2, long j3, float f, int i, C1565Pb c1565Pb, float f2, C0482Eq c0482Eq, int i2) {
        InterfaceC3024bA interfaceC3024bA = this.O.c;
        C0734Hb c0734HbA = this.R;
        if (c0734HbA == null) {
            c0734HbA = AbstractC5808la3.a();
            c0734HbA.q(1);
            this.R = c0734HbA;
        }
        long jB = f2 == 1.0f ? j : C8427vM.b(C8427vM.d(j) * f2, j);
        if (!C8427vM.c(Qh3.b(((Paint) c0734HbA.b).getColor()), jB)) {
            c0734HbA.i(jB);
        }
        if (((Shader) c0734HbA.c) != null) {
            c0734HbA.m(null);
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
        interfaceC3024bA.p(j2, j3, c0734HbA);
    }

    @Override // defpackage.InterfaceC2990b30
    public final void y0(C6613ob c6613ob, long j, long j2, long j3, long j4, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i, int i2) {
        this.O.c.h(c6613ob, j, j2, j3, j4, c(null, abstractC3525d30, f, c0482Eq, i, i2));
    }

    @Override // defpackage.InterfaceC2990b30
    public final void z(C4006eq2 c4006eq2, long j, long j2, float f, AbstractC3525d30 abstractC3525d30, C0482Eq c0482Eq, int i) {
        this.O.c.v(C1935Sp1.e(j), C1935Sp1.f(j), C2088Ub2.d(j2) + C1935Sp1.e(j), C2088Ub2.b(j2) + C1935Sp1.f(j), 0.0f, 360.0f, c(c4006eq2, abstractC3525d30, f, c0482Eq, i, 1));
    }
}
