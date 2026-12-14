package defpackage;

/* JADX INFO: renamed from: vL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8424vL0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8424vL0(C2397Xb c2397Xb, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(2);
        this.Q = c2397Xb;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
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
                    c7639sQ.b0(-1139314974);
                    InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                    boolean zG = c7639sQ.g(interfaceC6123mk1);
                    InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
                    boolean zG2 = zG | c7639sQ.g(interfaceC0035Ai0);
                    Object objQ = c7639sQ.Q();
                    if (zG2 || objQ == C6300nQ.a) {
                        objQ = new C6216n6((DL0) interfaceC0035Ai0, interfaceC6123mk1, 7);
                        c7639sQ.l0(objQ);
                    }
                    c7639sQ.r(false);
                    AbstractC6905pf3.c((InterfaceC0035Ai0) objQ, null, false, null, null, null, null, null, null, ZF2.m(1971345783, c7639sQ, new C3698dh(interfaceC6123mk1, 11)), c7639sQ, 805306368, 510);
                    AbstractC6905pf3.c(this.R, null, false, null, null, null, null, null, null, IO.i, c7639sQ, 805306368, 510);
                    c7639sQ.r(true);
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ2, 0);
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
                    Ve3.g(c7639sQ2, C4962iQ.f, c3118bX1B2);
                    Ve3.g(c7639sQ2, C4962iQ.e, ab1N2);
                    MP mp2 = C4962iQ.g;
                    if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                        AbstractC6494o8.n(i2, c7639sQ2, i2, mp2);
                    }
                    Ve3.g(c7639sQ2, C4962iQ.d, interfaceC3170bi1C2);
                    InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                    AbstractC6905pf3.c(this.Q, null, !AbstractC5257jX0.b(interfaceC6123mk2), null, null, null, null, null, null, OO.z, c7639sQ2, 805306368, 506);
                    AbstractC6905pf3.c(this.R, null, !((Boolean) interfaceC6123mk2.getValue()).booleanValue(), null, null, null, null, null, null, OO.A, c7639sQ2, 805306368, 506);
                    c7639sQ2.r(true);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8424vL0(InterfaceC6123mk1 interfaceC6123mk1, DL0 dl0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(2);
        this.S = interfaceC6123mk1;
        this.Q = dl0;
        this.R = interfaceC0035Ai0;
    }
}
