package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class AG extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0347Di0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AG(int i, MZ0 mz0) {
        super(3);
        this.Q = i;
        this.R = mz0;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    DA2.b(AbstractC5952m63.i(R.string.toolsui_chess_promote, c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ, 0, 1572864, 65530);
                    C7184qi c7184qiG = AbstractC8255ui.g(8);
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(c7184qiG, C8289uq0.X, c7639sQ, 6);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z) {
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
                    c7639sQ.b0(1781596984);
                    Iterator it = AbstractC6820pM.i(5, 4, 3, 2).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 60);
                        float f = AbstractC0039Aj0.p1;
                        InterfaceC3170bi1 interfaceC3170bi1B = C4401gJ2.b(1, C0247Cj0.h, a.b(AbstractC7183qh3.a(interfaceC3170bi1L, RW1.b(f)), C0247Cj0.c, AbstractC5416k63.a), RW1.b(f));
                        c7639sQ.b0(1781610587);
                        InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.R;
                        boolean zG = c7639sQ.g(interfaceC0139Bi0) | c7639sQ.e(iIntValue);
                        Object objQ = c7639sQ.Q();
                        C6536oI c6536oI = C6300nQ.a;
                        if (zG || objQ == c6536oI) {
                            objQ = new C9207yG(iIntValue, 0, (A1) interfaceC0139Bi0);
                            c7639sQ.l0(objQ);
                        }
                        c7639sQ.r(false);
                        InterfaceC3170bi1 interfaceC3170bi1E = a.e(interfaceC3170bi1B, false, null, null, (InterfaceC0035Ai0) objQ, 7);
                        InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
                        int i2 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1E);
                        InterfaceC5228jQ.g.getClass();
                        C4643hD0 c4643hD1 = C4962iQ.b;
                        if (!z) {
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
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ, i2, mp2);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
                        InterfaceC3170bi1 interfaceC3170bi1L2 = d.l(c2527Yh1, 52);
                        c7639sQ.b0(1202833591);
                        int i3 = this.Q;
                        boolean zE = c7639sQ.e(i3) | c7639sQ.e(iIntValue);
                        Object objQ2 = c7639sQ.Q();
                        if (zE || objQ2 == c6536oI) {
                            objQ2 = new C9475zG(i3, iIntValue);
                            c7639sQ.l0(objQ2);
                        }
                        c7639sQ.r(false);
                        AbstractC6106mg3.a(interfaceC3170bi1L2, (InterfaceC0139Bi0) objQ2, c7639sQ, 6);
                        c7639sQ.r(true);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C6986pz0 c6986pz0X = AbstractC6726p03.x();
                    String strI = AbstractC5952m63.i(R.string.settings_core_hub_connectors_title, c7639sQ2);
                    String strI2 = AbstractC5952m63.i(R.string.settings_core_hub_connectors_sub, c7639sQ2);
                    c7639sQ2.b0(1454548672);
                    int i4 = this.Q;
                    String strJ = i4 > 0 ? AbstractC5952m63.j(R.string.settings_core_hub_connectors_count, new Object[]{String.valueOf(i4)}, c7639sQ2) : null;
                    c7639sQ2.r(false);
                    AbstractC2904ai3.i(c6986pz0X, strI, (InterfaceC0035Ai0) this.R, null, strI2, strJ, 0L, false, "page.connectors", c7639sQ2, 113246208, 72);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AG(A1 a1, int i) {
        super(3);
        this.R = a1;
        this.Q = i;
    }
}
