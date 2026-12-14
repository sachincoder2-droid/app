package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class OV0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ double P;
    public final /* synthetic */ double Q;
    public final /* synthetic */ double R;
    public final /* synthetic */ Double S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OV0(double d, double d2, double d3, Double d4) {
        super(3);
        this.P = d;
        this.Q = d2;
        this.R = d3;
        this.S = d4;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C2527Yh1 c2527Yh1;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            String strI = AbstractC5952m63.i(R.string.toolsui_market_total_pnl, c7639sQ);
            ZA2 za2P = C6536oI.P();
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2P, c7639sQ, 0, 0, 65530);
            C2527Yh1 c2527Yh2 = C2527Yh1.b;
            AbstractC4857i13.a(c7639sQ, d.f(c2527Yh2, AbstractC7156qc1.a));
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Z, c7639sQ, 48);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh2);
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
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            double d = this.R;
            DA2.b((d >= 0.0d ? "+" : "").concat(AbstractC6369nf3.e(d)), null, AbstractC7864tF0.i(d >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.O(), c7639sQ, 0, 0, 65530);
            C7639sQ c7639sQ2 = c7639sQ;
            c7639sQ2.b0(956490990);
            Double d2 = this.S;
            if (d2 != null) {
                AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh2, AbstractC7156qc1.b));
                c2527Yh1 = c2527Yh2;
                DA2.b(AbstractC9264yU0.F(d2.doubleValue()), a.q(c2527Yh2, 0.0f, 0.0f, 0.0f, 4, 7), AbstractC7864tF0.i(d >= 0.0d), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.N(), c7639sQ2, 48, 0, 65528);
                c7639sQ2 = c7639sQ2;
            } else {
                c2527Yh1 = c2527Yh2;
            }
            c7639sQ2.r(false);
            c7639sQ2.r(true);
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, AbstractC7156qc1.b));
            String strJ = AbstractC5952m63.j(R.string.toolsui_market_invested, new Object[]{AbstractC6369nf3.e(this.P), AbstractC6369nf3.e(this.Q)}, c7639sQ2);
            ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            c4506gi.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
        }
        return UG2.a;
    }
}
