package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2289Wa extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2289Wa(InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        String strG;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        UG2 ug2 = UG2.a;
        InterfaceC2232Vl2 interfaceC2232Vl2 = this.Q;
        int i = 0;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    ((InterfaceC0555Fi0) interfaceC2232Vl2.getValue()).j(c7639sQ, 0);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    Z93.c(AbstractC5673l42.b(c2527Yh1, false, G1.p0), ZF2.m(-533674951, c7639sQ2, new C2289Wa((InterfaceC6123mk1) interfaceC2232Vl2, i)), c7639sQ2, 48);
                }
                return ug2;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    EQ eq = AbstractC4208fc.a;
                    ((InterfaceC0555Fi0) interfaceC2232Vl2.getValue()).j(c7639sQ3, 0);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    DA2.b(AbstractC5952m63.j(R.string.shell_app_forget_body, new Object[]{AbstractC6552oM.Q((List) interfaceC2232Vl2.getValue(), "\n", null, null, C3640dU0.p0, 30)}, c7639sQ4), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c7639sQ4, 0, 0, 131070);
                }
                return ug2;
            case 4:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ5.P;
                    AB1 ab1N = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ5, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ5.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(c4643hD0);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ5, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ5, i2, mp);
                    }
                    Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C);
                    b bVar = b.a;
                    C6986pz0 c6986pz0P = AbstractC6726p03.P();
                    if (((Number) ((InterfaceC6123mk1) interfaceC2232Vl2).getValue()).intValue() > 0) {
                        c7639sQ5.b0(-80630386);
                        strG = AbstractC5952m63.j(R.string.shell_app_notifications_unread, new Object[]{String.valueOf(((Number) interfaceC2232Vl2.getValue()).intValue())}, c7639sQ5);
                        c7639sQ5.r(false);
                    } else {
                        strG = AbstractC7896tN0.g(c7639sQ5, -80457716, R.string.shell_common_notifications, c7639sQ5, false);
                    }
                    String str = strG;
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0P, str, null, C4506gi.c().p, c7639sQ5, 0, 4);
                    c7639sQ5.b0(274508750);
                    if (((Number) interfaceC2232Vl2.getValue()).intValue() > 0) {
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(bVar.b(c2527Yh1, C8289uq0.Q), 8), RW1.a);
                        c4506gi.a();
                        AbstractC1837Rr.a(a.b(interfaceC3170bi1A, C4506gi.c().m, AbstractC5416k63.a), c7639sQ5, 0);
                    }
                    c7639sQ5.r(false);
                    c7639sQ5.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(c2527Yh1, false, C1371Ne1.Y);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i3 = c7639sQ6.P;
                    AB1 ab1N2 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ6, interfaceC3170bi1B);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD1 = C4962iQ.b;
                    if (!(c7639sQ6.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD1);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ6, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i3))) {
                        AbstractC6494o8.n(i3, c7639sQ6, i3, mp2);
                    }
                    Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C2);
                    ((InterfaceC0555Fi0) interfaceC2232Vl2.getValue()).j(c7639sQ6, 0);
                    c7639sQ6.r(true);
                }
                return ug2;
        }
    }
}
