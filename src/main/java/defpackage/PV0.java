package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class PV0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ InterfaceC0139Bi0 P;
    public final /* synthetic */ C2354Wq0 Q;
    public final /* synthetic */ C0029Ag2 R;
    public final /* synthetic */ Double S;
    public final /* synthetic */ double T;
    public final /* synthetic */ Double U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PV0(JV0 jv0, C2354Wq0 c2354Wq0, C0029Ag2 c0029Ag2, Double d, double d2, Double d3) {
        super(3);
        this.P = jv0;
        this.Q = c2354Wq0;
        this.R = c0029Ag2;
        this.S = d;
        this.T = d2;
        this.U = d3;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strConcat;
        long jI;
        C7639sQ c7639sQ;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C1309Mp c1309Mp = C8289uq0.Y;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ2, 48);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            C6536oI c6536oI = AbstractC8255ui.c;
            MM mmA = KM.a(c6536oI, C8289uq0.a0, c7639sQ2, 0);
            int i2 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, layoutWeightElement);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, mmA);
            Ve3.g(c7639sQ2, mp2, ab1N2);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
            C2354Wq0 c2354Wq0 = this.Q;
            String str = c2354Wq0.a;
            ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
            String strE = AbstractC6369nf3.e(c2354Wq0.c);
            String strE2 = AbstractC6369nf3.e(c2354Wq0.d);
            c7639sQ2.b0(-639933832);
            C0029Ag2 c0029Ag2 = this.R;
            String strJ = c0029Ag2 == null ? null : AbstractC5952m63.j(R.string.toolsui_market_ltp, new Object[]{AbstractC6369nf3.e(c0029Ag2.d)}, c7639sQ2);
            c7639sQ2.r(false);
            c7639sQ2.b0(-639933833);
            if (strJ == null) {
                strJ = AbstractC5952m63.i(R.string.toolsui_market_no_price, c7639sQ2);
            }
            c7639sQ2.r(false);
            StringBuilder sb = new StringBuilder();
            sb.append(strE);
            sb.append(" @ ");
            sb.append(strE2);
            String strH = NK.h(sb, " · ", strJ);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
            c7639sQ2.r(true);
            MM mmA2 = KM.a(c6536oI, C8289uq0.c0, c7639sQ2, 48);
            int i3 = c7639sQ2.P;
            AB1 ab1N3 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, mmA2);
            Ve3.g(c7639sQ2, mp2, ab1N3);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C3);
            Double d = this.S;
            if (d == null) {
                strConcat = "—";
            } else {
                strConcat = (d.doubleValue() >= 0.0d ? "+" : "").concat(AbstractC6369nf3.e(d.doubleValue()));
            }
            String str2 = strConcat;
            ZA2 za2B2 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
            if (d == null) {
                c4506gi.a();
                jI = C4506gi.c().q;
            } else {
                jI = AbstractC7864tF0.i(d.doubleValue() >= 0.0d);
            }
            DA2.b(str2, null, jI, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ2, 0, 0, 65530);
            double d2 = this.T;
            Double d3 = this.U;
            Double dC = AbstractC6369nf3.c(d2, d3 != null ? d3.doubleValue() : d2);
            c7639sQ2.b0(-639904396);
            if (dC == null) {
                c7639sQ = c7639sQ2;
            } else {
                double dDoubleValue = dC.doubleValue();
                DA2.b(AbstractC9264yU0.F(dDoubleValue), null, AbstractC7864tF0.i(dDoubleValue >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                c7639sQ = c7639sQ2;
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
            c7639sQ.b0(1041594015);
            InterfaceC0139Bi0 interfaceC0139Bi0 = this.P;
            boolean zG = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.g(c2354Wq0);
            Object objQ = c7639sQ.Q();
            if (zG || objQ == C6300nQ.a) {
                objQ = new C1458Oa0(18, (JV0) interfaceC0139Bi0, c2354Wq0);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            Ze3.a((InterfaceC0035Ai0) objQ, d.l(c2527Yh1, 28), false, null, null, MO.d, c7639sQ, 196656, 28);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
