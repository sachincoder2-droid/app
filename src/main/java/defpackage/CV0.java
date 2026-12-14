package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class CV0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4357g9 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CV0(C4357g9 c4357g9, int i) {
        super(3);
        this.P = i;
        this.Q = c4357g9;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, c1309Mp, c7639sQ, 48);
                    int i = c7639sQ.P;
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3341cM1.a(d.l(c2527Yh1, 16), C4506gi.c().k, 2, 0L, 0, c7639sQ, 390, 24);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, AbstractC7156qc1.c));
                    C4357g9 c4357g9 = this.Q;
                    String str = c4357g9.d;
                    ZA2 za2N = C6536oI.N();
                    c4506gi.a();
                    DA2.b(str, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ, 0, 0, 65530);
                    c7639sQ.r(true);
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, AbstractC7156qc1.b));
                    List<C4893i9> list = c4357g9.g;
                    String strValueOf = String.valueOf(list.size());
                    int size = c4357g9.f.size();
                    int size2 = list.size();
                    if (size < size2) {
                        size = size2;
                    }
                    String strJ = AbstractC5952m63.j(R.string.toolsui_market_angles, new Object[]{strValueOf, String.valueOf(size)}, c7639sQ);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    C2527Yh1 c2527Yh2 = c2527Yh1;
                    DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                    for (C4893i9 c4893i9 : list) {
                        C2527Yh1 c2527Yh3 = c2527Yh2;
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, AbstractC7156qc1.b));
                        String str2 = c4893i9.a;
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        DA2.b(str2, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                        String strP0 = AbstractC5868ln2.p0(160, c4893i9.b);
                        ZA2 za2R = C6536oI.R();
                        c4506gi2.a();
                        DA2.b(strP0, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2R, c7639sQ, 0, 0, 65530);
                        c2527Yh2 = c2527Yh3;
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                InterfaceC3170bi1 interfaceC3170bi1Q = a.q(C2527Yh1.b, 0.0f, AbstractC7156qc1.c, 0.0f, 0.0f, 13);
                MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                int i2 = c7639sQ2.P;
                AB1 ab1N2 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1Q);
                InterfaceC5228jQ.g.getClass();
                C4643hD0 c4643hD1 = C4962iQ.b;
                if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD1);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                MP mp2 = C4962iQ.g;
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                }
                Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                AbstractC9264yU0.l(0, c7639sQ2, this.Q.h);
                c7639sQ2.r(true);
                return UG2.a;
        }
    }
}
