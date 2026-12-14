package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* JADX INFO: renamed from: nB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6240nB extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6240nB(String str, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(3);
        this.P = i;
        this.Q = str;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                InterfaceC3170bi1 interfaceC3170bi1N = a.n(androidx.compose.foundation.a.b(AbstractC7183qh3.a(C2527Yh1.b, RW1.b(16)), Qh3.d(3424326154L), AbstractC5416k63.a), 18, 8);
                InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                int i2 = c7639sQ.P;
                AB1 ab1N = c7639sQ.n();
                InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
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
                Ve3.g(c7639sQ, C4962iQ.f, interfaceC2611Zc1E);
                Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                MP mp = C4962iQ.g;
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                }
                Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                String str = (String) interfaceC6123mk1.getValue();
                if (str == null) {
                    str = "";
                }
                DA2.b(str, null, Qh3.d(AbstractC2894ag3.b((String) interfaceC6123mk1.getValue(), this.Q) ? 4294937216L : 4294959234L), Xa3.m(30), null, C1794Rg0.X, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ, 199680, 0, 131026);
                c7639sQ.r(true);
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    if (((Boolean) this.R.getValue()).booleanValue()) {
                        i = R.string.settings_voice_common_listening;
                    } else {
                        i = AbstractC2894ag3.b(this.Q, "other") ? R.string.settings_voice_guardian_test_other : R.string.settings_voice_guardian_test_voice;
                    }
                    String strI = AbstractC5952m63.i(i, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI, null, C4506gi.c().k, 0L, null, C1794Rg0.V, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, c7639sQ2, 196608, 3072, 122842);
                }
                return UG2.a;
        }
    }
}
