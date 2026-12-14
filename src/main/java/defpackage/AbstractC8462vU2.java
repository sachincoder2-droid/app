package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: vU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8462vU2 {
    public static final long a = Qh3.d(4279310375L);
    public static final long b;
    public static final long c;
    public static final long d;

    static {
        C4506gi c4506gi = C4506gi.a;
        c4506gi.a();
        b = C4506gi.c().p;
        c4506gi.a();
        c = C4506gi.c().q;
        d = Qh3.d(4285442303L);
    }

    public static final void a(AbstractC4811hr abstractC4811hr, C7639sQ c7639sQ, int i) {
        int i2;
        long j;
        c7639sQ.d0(-2095129177);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(abstractC4811hr) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            boolean z = abstractC4811hr instanceof C3739dr;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            if (z) {
                c7639sQ.b0(2083916840);
                C3739dr c3739dr = (C3739dr) abstractC4811hr;
                String str = c3739dr.a;
                boolean z2 = c3739dr.b;
                if (z2) {
                    j = b;
                } else {
                    C4506gi.a.a();
                    j = C4506gi.c().l;
                }
                DA2.b(str, a.q(c2527Yh1, 0.0f, z2 ? 4 : 8, 0.0f, 0.0f, 13), j, Xa3.m(z2 ? 28 : 20), null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 196608, 0, 131024);
                c7639sQ.r(false);
            } else if (abstractC4811hr instanceof C4543gr) {
                c7639sQ.b0(-1872429972);
                DA2.b(((C4543gr) abstractC4811hr).a, null, b, Xa3.m(17), null, null, null, 0L, null, null, Xa3.m(24), 0, false, 0, 0, null, null, c7639sQ, 3456, 6, 130034);
                c7639sQ.r(false);
            } else {
                boolean z3 = abstractC4811hr instanceof C2937ar;
                InterfaceC5041ii interfaceC5041ii = c7639sQ.a;
                if (z3) {
                    c7639sQ.b0(-1872426615);
                    InterfaceC3170bi1 interfaceC3170bi1Q = a.q(c2527Yh1, 6, 0.0f, 0.0f, 0.0f, 14);
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                    int i3 = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ, i3, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    C4506gi.a.a();
                    DA2.b("•", null, C4506gi.c().k, Xa3.m(17), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3078, 0, 131058);
                    DA2.b(((C2937ar) abstractC4811hr).a, null, b, Xa3.m(17), null, null, null, 0L, null, null, Xa3.m(24), 0, false, 0, 0, null, null, c7639sQ, 3456, 6, 130034);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else if (abstractC4811hr instanceof C3472cr) {
                    c7639sQ.b0(-1872419112);
                    InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(c2527Yh1, 1.0f), 0.0f, 6, 1);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                    int i4 = c7639sQ.P;
                    AB1 ab1N2 = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(interfaceC5041ii instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD1);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ, i4, mp2);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                    DA2.b(((C3472cr) abstractC4811hr).a, null, d, Xa3.m(24), null, null, AbstractC7442rg0.R, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, null, c7639sQ, 3456, 0, 130482);
                    c7639sQ.r(true);
                    c7639sQ.r(false);
                } else if (abstractC4811hr instanceof C4275fr) {
                    c7639sQ.b0(-1872405673);
                    c((C4275fr) abstractC4811hr, c7639sQ, 0);
                    c7639sQ.r(false);
                } else if (abstractC4811hr instanceof C4007er) {
                    c7639sQ.b0(-1872400850);
                    c7639sQ.r(false);
                } else if (AbstractC2894ag3.b(abstractC4811hr, C3205br.a)) {
                    c7639sQ.b0(2085156561);
                    AbstractC5927m13.a(0.0f, 390, 2, C8427vM.b(0.3f, c), c7639sQ, a.o(c2527Yh1, 0.0f, 6, 1));
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(2085292248);
                    c7639sQ.r(false);
                }
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(abstractC4811hr, i, 21);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ, boolean z) {
        int i2;
        long j;
        c7639sQ.d0(-1790208906);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "dot"), 0.4f, 1.0f, Ea3.d(Ea3.h(800, 0, null, 6), 2, 4), "dotAlpha", c7639sQ, 29112, 0);
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 9), RW1.a);
            if (z) {
                C4506gi.a.a();
                j = C4506gi.c().k;
            } else {
                j = c;
            }
            AbstractC1837Rr.a(androidx.compose.foundation.a.b(interfaceC3170bi1A, C8427vM.b(z ? ((Number) c9184yA0C.R.getValue()).floatValue() : 0.5f, j), AbstractC5416k63.a), c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 6));
            c7639sQ.b0(-1777532118);
            String strI = z ? AbstractC5952m63.i(R.string.shell_study_listening, c7639sQ) : "•";
            c7639sQ.r(false);
            DA2.b(strI, null, c, Xa3.m(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3456, 0, 131058);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 4));
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C3(i, 3, z);
        }
    }

    public static final void c(C4275fr c4275fr, C7639sQ c7639sQ, int i) {
        int i2;
        boolean z;
        c7639sQ.d0(-718042207);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(c4275fr) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(d.d(c2527Yh1, 1.0f), 0.0f, 4, 1);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1F = d.f(d.d(c2527Yh1, 1.0f), 120);
            c7639sQ.b0(1527016980);
            boolean z2 = (i2 & 14) == 4;
            Object objQ = c7639sQ.Q();
            if (z2 || objQ == C6300nQ.a) {
                objQ = new C2316Wg2(c4275fr, 16);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            AbstractC6106mg3.a(interfaceC3170bi1F, (InterfaceC0139Bi0) objQ, c7639sQ, 6);
            c7639sQ.b0(1527069175);
            if (!AbstractC8011tn2.o(c4275fr.b)) {
                DA2.b(c4275fr.b, null, c, Xa3.m(14), null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, null, c7639sQ, 3456, 0, 130546);
                z = false;
            } else {
                z = false;
            }
            c7639sQ.r(z);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(c4275fr, i, 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v41 */
    public static final void d(C8730wU2 c8730wU2, boolean z, XZ0 xz0, C7639sQ c7639sQ, int i) {
        ?? r2;
        c7639sQ.d0(-1007311929);
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        FillElement fillElement = d.c;
        InterfaceC3170bi1 interfaceC3170bi1M = a.m(androidx.compose.foundation.a.a(fillElement, AbstractC5386k03.e(), null, 6), 12);
        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
        int i2 = c7639sQ.P;
        AB1 ab1N = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1M);
        InterfaceC5228jQ.g.getClass();
        C4643hD0 c4643hD0 = C4962iQ.b;
        boolean z2 = c7639sQ.a instanceof InterfaceC5041ii;
        if (!z2) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        MP mp = C4962iQ.f;
        Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
        MP mp2 = C4962iQ.e;
        Ve3.g(c7639sQ, mp2, ab1N);
        MP mp3 = C4962iQ.g;
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
        }
        MP mp4 = C4962iQ.d;
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
        float f = 20;
        InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, C8427vM.b(0.25f, AbstractC5386k03.f().l), androidx.compose.foundation.a.b(AbstractC7183qh3.a(fillElement, RW1.b(f)), a, AbstractC5416k63.a), RW1.b(f));
        C6536oI c6536oI = AbstractC8255ui.c;
        C1206Lp c1206Lp = C8289uq0.a0;
        MM mmA = KM.a(c6536oI, c1206Lp, c7639sQ, 0);
        int i3 = c7639sQ.P;
        AB1 ab1N2 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
        if (!z2) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, mmA);
        Ve3.g(c7639sQ, mp2, ab1N2);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
        InterfaceC3170bi1 interfaceC3170bi1P = a.p(d.d(c2527Yh1, 1.0f), 18, 8, 6, 4);
        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
        int i4 = c7639sQ.P;
        AB1 ab1N3 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1P);
        if (!z2) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, c3118bX1B);
        Ve3.g(c7639sQ, mp2, ab1N3);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
            AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
        c7639sQ.b0(891941555);
        String strI = c8730wU2.a;
        if (AbstractC8011tn2.o(strI)) {
            strI = AbstractC5952m63.i(R.string.shell_study_title, c7639sQ);
        }
        c7639sQ.r(false);
        long j = AbstractC5386k03.f().k;
        long jM = Xa3.m(16);
        C1794Rg0 c1794Rg0 = C1794Rg0.V;
        long jM2 = Xa3.m(1);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        DA2.b(strI, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, jM, null, c1794Rg0, null, jM2, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 12782592, 0, 130896);
        b((i >> 3) & 14, c7639sQ, z);
        Ze3.a(xz0, null, false, null, null, RP.a, c7639sQ, ((i >> 6) & 14) | 196608, 30);
        c7639sQ.r(true);
        AbstractC5927m13.a(0.0f, 0, 3, C8427vM.b(0.15f, AbstractC5386k03.f().l), c7639sQ, null);
        InterfaceC3170bi1 interfaceC3170bi1N = a.n(AbstractC9058xh3.d(Dg3.h(fillElement), AbstractC9058xh3.c(0, c7639sQ, 0, 1)), 22, 16);
        MM mmA2 = KM.a(AbstractC8255ui.g(10), c1206Lp, c7639sQ, 6);
        int i5 = c7639sQ.P;
        AB1 ab1N4 = c7639sQ.n();
        InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
        if (!z2) {
            AbstractC2904ai3.m();
            throw null;
        }
        c7639sQ.f0();
        if (c7639sQ.O) {
            c7639sQ.m(c4643hD0);
        } else {
            c7639sQ.o0();
        }
        Ve3.g(c7639sQ, mp, mmA2);
        Ve3.g(c7639sQ, mp2, ab1N4);
        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
            AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
        }
        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C4);
        c7639sQ.b0(891973750);
        List list = c8730wU2.b;
        if (list.isEmpty()) {
            DA2.b(AbstractC5952m63.i(R.string.shell_study_empty, c7639sQ), null, c, Xa3.m(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 3456, 0, 131058);
            r2 = 0;
        } else {
            r2 = 0;
        }
        c7639sQ.r(r2);
        c7639sQ.b0(891982520);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((AbstractC4811hr) it.next(), c7639sQ, r2);
        }
        c7639sQ.r(r2);
        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 40));
        c7639sQ.r(true);
        c7639sQ.r(true);
        c7639sQ.r(true);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new BR(c8730wU2, z, xz0, i, 12);
        }
    }
}
