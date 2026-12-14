package defpackage;

import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: Mm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1299Mm1 {
    public static final List a = AbstractC6820pM.i(new C8427vM(Qh3.d(4294926290L)), new C8427vM(Qh3.d(4290276351L)), new C8427vM(Qh3.d(4284134655L)), new C8427vM(Qh3.d(4294933176L)));

    public static final void a(float f, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1061404293);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.d(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC3692df3.a(d.f(d.p(C2527Yh1.b, 190), 10), null, false, ZF2.m(-748553125, c7639sQ, new VH(f, 1)), c7639sQ, 3078);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1092Km1(f, i);
        }
    }

    public static final void b(InterfaceC3170bi1 interfaceC3170bi1, C7639sQ c7639sQ, int i) {
        C9184yA0 c9184yA0;
        c7639sQ.d0(2005247478);
        if ((((i & 14) == 0 ? (c7639sQ.g(interfaceC3170bi1) ? 4 : 2) | i : i) & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            BA0 ba0H = AbstractC9048xf3.h(0, c7639sQ, "neonSplash");
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(6000, 0, AbstractC6207n40.d, 2), 0, 6), "clock", c7639sQ, 29112, 0);
            CV cv = AbstractC6207n40.a;
            C9184yA0 c9184yA0C2 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(1600, 0, cv, 2), 2, 4), "breath", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C3 = AbstractC9048xf3.c(ba0H, 1.04f, 1.13f, Ea3.d(Ea3.h(9000, 0, cv, 2), 2, 4), "zoom", c7639sQ, 29112, 0);
            C9184yA0 c9184yA0C4 = AbstractC9048xf3.c(ba0H, 0.0f, 1.0f, Ea3.d(Ea3.h(1400, 0, cv, 2), 0, 6), "bar", c7639sQ, 29112, 0);
            c7639sQ.b0(1001708717);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = PU0.a(0.0f);
                c7639sQ.l0(objQ);
            }
            C2505Yc c2505Yc = (C2505Yc) objQ;
            c7639sQ.r(false);
            A03.e(c7639sQ, new C1196Lm1(c2505Yc, null), UG2.a);
            c7639sQ.b0(1001713099);
            Object objQ2 = c7639sQ.Q();
            float f = 0.6f;
            if (objQ2 == obj) {
                XW2 xw2A = AbstractC9048xf3.a(7);
                int i2 = 11;
                ArrayList arrayList = new ArrayList(11);
                int i3 = 0;
                while (i3 < i2) {
                    float fD = (xw2A.d() * 0.88f) + 0.06f;
                    float fD2 = (xw2A.d() * 13.0f) + 9.0f;
                    float fD3 = (xw2A.d() * 0.8f) + f;
                    float fD4 = xw2A.d();
                    float fD5 = (xw2A.d() * 14.0f) + 6.0f;
                    List list = a;
                    arrayList.add(new C8021tq0(fD, fD2, fD3, fD4, fD5, ((C8427vM) list.get(i3 % list.size())).a));
                    i3++;
                    c9184yA0C4 = c9184yA0C4;
                    i2 = 11;
                    f = 0.6f;
                }
                c9184yA0 = c9184yA0C4;
                c7639sQ.l0(arrayList);
                objQ2 = arrayList;
            } else {
                c9184yA0 = c9184yA0C4;
            }
            List list2 = (List) objQ2;
            Object objI = AbstractC9355yo2.i(1001714442, c7639sQ, false);
            if (objI == obj) {
                XW2 xw2A2 = AbstractC9048xf3.a(21);
                ArrayList arrayList2 = new ArrayList(22);
                for (int i4 = 0; i4 < 22; i4++) {
                    arrayList2.add(new C1089Kl2((xw2A2.d() * 0.9f) + 0.05f, (xw2A2.d() * 0.3f) + 0.02f, (xw2A2.d() * 2.4f) + 1.2f, xw2A2.d()));
                }
                c7639sQ.l0(arrayList2);
                objI = arrayList2;
            }
            List list3 = (List) objI;
            c7639sQ.r(false);
            FillElement fillElement = d.c;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(interfaceC3170bi1.k(fillElement), AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i5 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            b bVar = b.a;
            AbstractC5375jy1 abstractC5375jy1D = AbstractC9291ya3.d(R.drawable.splash_neon_night, c7639sQ);
            C8770wd3 c8770wd3 = C6044mT.a;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            AbstractC5030if3.a(abstractC5375jy1D, null, a.a(fillElement, new C1562Pa0(28, c2505Yc, c9184yA0C3)), null, c8770wd3, 0.0f, null, c7639sQ, 24632, 104);
            AbstractC6106mg3.a(fillElement, new C5670l4(list3, list2, c9184yA0C2, c9184yA0C, 23), c7639sQ, 6);
            InterfaceC3170bi1 interfaceC3170bi1A2 = O93.a(androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.a.q(Dg3.i(d.d(bVar.b(c2527Yh1, C8289uq0.V), 1.0f)), 0.0f, 0.0f, 0.0f, 54, 7), 0.0f, (1.0f - ((Number) c2505Yc.d()).floatValue()) * 24, 1), ((Number) c2505Yc.d()).floatValue());
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.b0, c7639sQ, 48);
            int i6 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A2);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i6))) {
                AbstractC6494o8.n(i6, c7639sQ, i6, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            long jB = C8427vM.b((((Number) c9184yA0C2.R.getValue()).floatValue() * 0.45f) + 0.55f, Qh3.d(4285511935L));
            String upperCase = AbstractC5952m63.i(R.string.shell_app_brand_maya, c7639sQ).toUpperCase(Locale.ROOT);
            C8514vg0 c8514vg0 = AbstractC7959tc1.a;
            DA2.b(upperCase, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new ZA2(Qh3.d(4294113023L), Xa3.m(52), C1794Rg0.X, c8514vg0, Xa3.m(14), new B92((((Number) c9184yA0C2.R.getValue()).floatValue() * 22.0f) + 28.0f, jB, 0L), 3, 0L, null, 16736088), c7639sQ, 0, 0, 65534);
            DA2.b(PU1.d(c2527Yh1, 6, c7639sQ, R.string.shell_app_splash_loading, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new ZA2(Qh3.d(4290761983L), Xa3.m(14), C1794Rg0.W, c8514vg0, Xa3.l(1.5d), new B92(14.0f, C8427vM.b(0.6f, Qh3.d(4294930392L)), 0L), 0, 0L, null, 16768856), c7639sQ, 0, 0, 65534);
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, 22));
            a(((Number) c9184yA0.R.getValue()).floatValue(), c7639sQ, 0);
            c7639sQ.r(true);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1733Qr(interfaceC3170bi1, i, 8);
        }
    }
}
