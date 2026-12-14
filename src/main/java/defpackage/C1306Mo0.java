package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Mo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1306Mo0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1306Mo0(String str, int i, String str2) {
        super(3);
        this.P = i;
        this.Q = str;
        this.R = str2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        boolean z;
        C7639sQ c7639sQ2;
        boolean z2;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    DA2.b(this.Q, AbstractC5673l42.b(C2527Yh1.b, false, C3461co0.g0), C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.t, c7639sQ3, 0, 1572864, 65528);
                    String str = this.R;
                    if (str != null && !AbstractC8011tn2.o(str)) {
                        DA2.b(this.R, null, C0247Cj0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.J, c7639sQ3, 0, 1572864, 65530);
                    }
                }
                return UG2.a;
            case 1:
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj;
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ4.i(interfaceC0555Fi0) ? 4 : 2;
                }
                int i = iIntValue;
                if ((i & 91) == 18 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ4.P;
                    AB1 ab1N = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ4, c2527Yh1);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
                    if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ4, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ4, i2, mp);
                    }
                    Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ4.b0(830509622);
                    if (this.Q.length() == 0) {
                        ZA2 za2B0 = C6536oI.b0(14.0f, 20.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(this.R, null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ4, 0, 0, 65530);
                        c7639sQ = c7639sQ4;
                        z = false;
                    } else {
                        c7639sQ = c7639sQ4;
                        z = false;
                    }
                    c7639sQ.r(z);
                    interfaceC0555Fi0.j(c7639sQ, Integer.valueOf(i & 14));
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 2:
                InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) obj;
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= c7639sQ5.i(interfaceC0555Fi1) ? 4 : 2;
                }
                int i3 = iIntValue2;
                if ((i3 & 91) == 18 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    C1413Np c1413Np = C8289uq0.R;
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(c1413Np, false);
                    int i4 = c7639sQ5.P;
                    AB1 ab1N2 = c7639sQ5.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ5, c2527Yh2);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
                    if (!(c7639sQ5.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ5.f0();
                    if (c7639sQ5.O) {
                        c7639sQ5.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ5.o0();
                    }
                    Ve3.g(c7639sQ5, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ5, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ5.O || !AbstractC2894ag3.b(c7639sQ5.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ5, i4, mp2);
                    }
                    Ve3.g(c7639sQ5, C4962iQ.d, interfaceC3170bi1C2);
                    c7639sQ5.b0(2073914816);
                    if (this.Q.length() == 0) {
                        c7639sQ5.b0(2073917171);
                        String strI = this.R;
                        if (strI == null) {
                            strI = AbstractC5952m63.i(R.string.shell_comp_input_placeholder, c7639sQ5);
                        }
                        c7639sQ5.r(false);
                        ZA2 za2B1 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                        C4506gi.a.a();
                        DA2.b(strI, null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ5, 0, 0, 65530);
                        c7639sQ2 = c7639sQ5;
                        z2 = false;
                    } else {
                        c7639sQ2 = c7639sQ5;
                        z2 = false;
                    }
                    c7639sQ2.r(z2);
                    interfaceC0555Fi1.j(c7639sQ2, Integer.valueOf(i3 & 14));
                    c7639sQ2.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                } else {
                    C2527Yh1 c2527Yh3 = C2527Yh1.b;
                    InterfaceC3170bi1 interfaceC3170bi1M = a.m(c2527Yh3, 16);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ6, 0);
                    int i5 = c7639sQ6.P;
                    AB1 ab1N3 = c7639sQ6.n();
                    InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ6, interfaceC3170bi1M);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    if (!(c7639sQ6.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ6.f0();
                    if (c7639sQ6.O) {
                        c7639sQ6.m(c4643hD0);
                    } else {
                        c7639sQ6.o0();
                    }
                    Ve3.g(c7639sQ6, C4962iQ.f, mmA);
                    Ve3.g(c7639sQ6, C4962iQ.e, ab1N3);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ6.O || !AbstractC2894ag3.b(c7639sQ6.Q(), Integer.valueOf(i5))) {
                        AbstractC6494o8.n(i5, c7639sQ6, i5, mp3);
                    }
                    Ve3.g(c7639sQ6, C4962iQ.d, interfaceC3170bi1C3);
                    C4506gi c4506gi = C4506gi.a;
                    c4506gi.a();
                    DA2.b(this.Q, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ6, 0, 0, 65530);
                    AbstractC4857i13.a(c7639sQ6, d.f(c2527Yh3, 6));
                    c4506gi.a();
                    DA2.b(this.R, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, Xa3.m(19), 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ6, 0, 6, 64506);
                    c7639sQ6.r(true);
                }
                return UG2.a;
        }
    }
}
