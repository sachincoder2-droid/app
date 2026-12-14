package defpackage;

/* JADX INFO: renamed from: ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3955ef extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0659Gi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3955ef(InterfaceC0659Gi0 interfaceC0659Gi0, int i) {
        super(2);
        this.P = i;
        this.Q = interfaceC0659Gi0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    Rg3 rg3 = AbstractC8255ui.b;
                    C1309Mp c1309Mp = C8289uq0.Y;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(rg3, c1309Mp, c7639sQ, 54);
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
                    this.Q.i(C3653dX1.a, c7639sQ, 6);
                    c7639sQ.r(true);
                }
                return UG2.a;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
                    int i2 = c7639sQ2.P;
                    AB1 ab1N2 = c7639sQ2.n();
                    InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh2);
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
                    this.Q.i(NM.a, c7639sQ2, 6);
                    c7639sQ2.r(true);
                }
                return UG2.a;
            case 2:
                C7639sQ c7639sQ3 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    this.Q.i(NM.a, c7639sQ3, 0);
                }
                return UG2.a;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    this.Q.i(C5830lf0.a, c7639sQ4, 6);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ5 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    this.Q.i(C3653dX1.a, c7639sQ5, 0);
                }
                return UG2.a;
        }
    }
}
