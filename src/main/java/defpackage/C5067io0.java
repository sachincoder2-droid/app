package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: io0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5067io0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ QW1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5067io0(QW1 qw1, String str, String str2, int i) {
        super(3);
        this.P = i;
        this.Q = qw1;
        this.R = str;
        this.S = str2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        boolean z;
        C7639sQ c7639sQ2;
        boolean z2;
        switch (this.P) {
            case 0:
                InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj;
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ3.i(interfaceC0555Fi0) ? 4 : 2;
                }
                int i = iIntValue;
                if ((i & 91) == 18 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1H = d.h(d.d(C2527Yh1.b, 1.0f), AbstractC0039Aj0.W0, 0.0f, 2);
                    long j = C0247Cj0.a;
                    QW1 qw1 = this.Q;
                    InterfaceC3170bi1 interfaceC3170bi1N = a.n(C4401gJ2.b(AbstractC0039Aj0.X0, C0247Cj0.q, androidx.compose.foundation.a.b(interfaceC3170bi1H, j, qw1), qw1), 14, 10);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.R, false);
                    int i2 = c7639sQ3.P;
                    AB1 ab1N = c7639sQ3.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai0 = C4962iQ.b;
                    if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ3.f0();
                    if (c7639sQ3.O) {
                        c7639sQ3.m(interfaceC0035Ai0);
                    } else {
                        c7639sQ3.o0();
                    }
                    Ve3.g(c7639sQ3, C4962iQ.f, interfaceC2611Zc1E);
                    Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
                    MP mp = C4962iQ.g;
                    if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ3, i2, mp);
                    }
                    Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
                    c7639sQ3.b0(2076189782);
                    if (this.R.length() == 0) {
                        DA2.b(this.S, null, C0247Cj0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.D, c7639sQ3, 0, 1575936, 57338);
                        c7639sQ = c7639sQ3;
                        z = false;
                    } else {
                        c7639sQ = c7639sQ3;
                        z = false;
                    }
                    c7639sQ.r(z);
                    interfaceC0555Fi0.j(c7639sQ, Integer.valueOf(i & 14));
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                InterfaceC0555Fi0 interfaceC0555Fi1 = (InterfaceC0555Fi0) obj;
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= c7639sQ4.i(interfaceC0555Fi1) ? 4 : 2;
                }
                int i3 = iIntValue2;
                if ((i3 & 91) == 18 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    InterfaceC3170bi1 interfaceC3170bi1H2 = d.h(d.d(C2527Yh1.b, 1.0f), AbstractC0039Aj0.W0, 0.0f, 2);
                    long j2 = C0247Cj0.a;
                    QW1 qw2 = this.Q;
                    InterfaceC3170bi1 interfaceC3170bi1N2 = a.n(C4401gJ2.b(AbstractC0039Aj0.X0, C0247Cj0.q, androidx.compose.foundation.a.b(interfaceC3170bi1H2, j2, qw2), qw2), 14, 10);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.R, false);
                    int i4 = c7639sQ4.P;
                    AB1 ab1N2 = c7639sQ4.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ4, interfaceC3170bi1N2);
                    InterfaceC5228jQ.g.getClass();
                    InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
                    if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ4.f0();
                    if (c7639sQ4.O) {
                        c7639sQ4.m(interfaceC0035Ai1);
                    } else {
                        c7639sQ4.o0();
                    }
                    Ve3.g(c7639sQ4, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ4, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i4))) {
                        AbstractC6494o8.n(i4, c7639sQ4, i4, mp2);
                    }
                    Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C2);
                    c7639sQ4.b0(485815231);
                    if (this.R.length() == 0) {
                        DA2.b(this.S, null, C0247Cj0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.D, c7639sQ4, 0, 1575936, 57338);
                        c7639sQ2 = c7639sQ4;
                        z2 = false;
                    } else {
                        c7639sQ2 = c7639sQ4;
                        z2 = false;
                    }
                    c7639sQ2.r(z2);
                    interfaceC0555Fi1.j(c7639sQ2, Integer.valueOf(i3 & 14));
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }
}
