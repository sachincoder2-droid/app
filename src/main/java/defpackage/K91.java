package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class K91 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K91(long j, Object obj, int i) {
        super(3);
        this.P = i;
        this.Q = j;
        this.R = obj;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2 = this.Q;
        UG2 ug2 = UG2.a;
        Object obj4 = this.R;
        C2527Yh1 c2527Yh1 = C2527Yh1.b;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    C0082Au c0082AuA = AbstractC0186Bu.a(this.Q, 0L, 0L, 0L, c7639sQ, 14);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
                    c7639sQ.b0(1976710092);
                    Object objQ = c7639sQ.Q();
                    if (objQ == C6300nQ.a) {
                        objQ = new YS0((InterfaceC6123mk1) obj4, 26);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    IH.c((InterfaceC0035Ai0) objQ, interfaceC3170bi1D, false, null, c0082AuA, null, null, null, null, TO.b, c7639sQ, 805306422, 492);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(c2527Yh1, 12, 10);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i = c7639sQ2.P;
                    AB1 ab1N = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ2.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ2.f0();
                    if (c7639sQ2.O) {
                        c7639sQ2.m(c4643hD0);
                    } else {
                        c7639sQ2.o0();
                    }
                    Ve3.g(c7639sQ2, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ2, i, mp);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C);
                    String strJ = AbstractC5952m63.j(R.string.settings_voice_subagents_plan_name, new Object[]{"DeepSeek flash"}, c7639sQ2);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(strJ, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f), c7639sQ2, 0, 0, 65530);
                    String strI = AbstractC5952m63.i(R.string.settings_voice_subagents_plan_note, c7639sQ2);
                    c4506gi.a();
                    DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj4;
                    String strI2 = AbstractC5952m63.i(((SE1) interfaceC2232Vl2.getValue()).a.l(j2) ? R.string.settings_voice_subagents_plan_idle : R.string.settings_voice_subagents_plan_in_use, c7639sQ2);
                    if (((SE1) interfaceC2232Vl2.getValue()).a.l(j2)) {
                        c4506gi.a();
                        j = C4506gi.c().m;
                    } else {
                        c4506gi.a();
                        j = C4506gi.c().q;
                    }
                    DA2.b(strI2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ2, 0, 0, 65530);
                    c7639sQ2.r(true);
                }
                return ug2;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    AbstractC4857i13.a(c7639sQ3, d.f(c2527Yh1, 4));
                    Qg3.a(j2, (InterfaceC0035Ai0) obj4, c7639sQ3, 0);
                }
                return ug2;
        }
    }
}
