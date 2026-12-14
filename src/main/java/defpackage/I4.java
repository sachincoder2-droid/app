package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class I4 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ I4(HH0 hh0, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(3);
        this.P = i;
        this.Q = (InterfaceC0035Ai0) hh0;
        this.R = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    AbstractC2190Vb0.b((XZ0) this.Q, this.R, c7639sQ, 0);
                    AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, 24));
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    Ki3 ki3 = AbstractC8255ui.a;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ2, 48);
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
                    C6986pz0 c6986pz0X = AbstractC6726p03.X();
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0X, null, d.l(c2527Yh1, 18), C4506gi.c().m, c7639sQ2, 432, 0);
                    float f = AbstractC7156qc1.b;
                    String strF = NK.f(c2527Yh1, f, c7639sQ2, R.string.shell_assistant_nudge_title, c7639sQ2);
                    ZA2 za2N = C6536oI.N();
                    c4506gi.a();
                    long j = C4506gi.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    DA2.b(strF, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2N, c7639sQ2, 0, 0, 65528);
                    c7639sQ2.r(true);
                    String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.a, c7639sQ2, R.string.shell_assistant_nudge_body, c7639sQ2);
                    ZA2 za2B0 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi.a();
                    DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ2, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f));
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ2, 48);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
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
                    Ve3.g(c7639sQ2, mp, c3118bX1B2);
                    Ve3.g(c7639sQ2, mp2, ab1N2);
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
                    }
                    Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
                    AbstractC3248c11.a(AbstractC5952m63.i(R.string.shell_assistant_nudge_button, c7639sQ2), this.Q, null, null, false, 0L, c7639sQ2, 0, 60);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, f));
                    AbstractC6905pf3.c(this.R, null, false, null, null, null, null, null, null, UN.a, c7639sQ2, 805306368, 510);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC9647zu2.c(AbstractC5952m63.i(R.string.system_tapsend_open, c7639sQ3), this.Q, c7639sQ3, 0);
                    AbstractC9647zu2.d(AbstractC5952m63.i(R.string.system_tapsend_close, c7639sQ3), this.R, c7639sQ3, 0);
                }
                return UG2.a;
        }
    }
}
