package defpackage;

import androidx.compose.ui.graphics.a;

/* JADX INFO: renamed from: Qz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1768Qz2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC2232Vl2 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ ZA2 S;
    public final /* synthetic */ InterfaceC0555Fi0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1768Qz2(ME2 me2, long j, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, int i) {
        super(2);
        this.P = i;
        this.Q = me2;
        this.R = j;
        this.S = za2;
        this.T = interfaceC0555Fi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    InterfaceC2232Vl2 interfaceC2232Vl2 = this.Q;
                    boolean zG = c7639sQ.g(interfaceC2232Vl2);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        objQ = new C8731wV((ME2) interfaceC2232Vl2, 11);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A = a.a(c2527Yh1, (InterfaceC0139Bi0) objQ);
                    InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    AbstractC2184Uz2.b(this.R, this.S, this.T, c7639sQ, 0);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    InterfaceC2232Vl2 interfaceC2232Vl3 = this.Q;
                    boolean zG2 = c7639sQ2.g(interfaceC2232Vl3);
                    Object objQ2 = c7639sQ2.Q();
                    if (zG2 || objQ2 == C6300nQ.a) {
                        objQ2 = new C8731wV((ME2) interfaceC2232Vl3, 12);
                        c7639sQ2.l0(objQ2);
                    }
                    InterfaceC3170bi1 interfaceC3170bi1A2 = a.a(c2527Yh2, (InterfaceC0139Bi0) objQ2);
                    InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.O, false);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1A2);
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
                    Ve3.g(c7639sQ2, C4962iQ.f, interfaceC2611Zc1E2);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    AbstractC2184Uz2.b(this.R, this.S, this.T, c7639sQ2, 0);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }
}
