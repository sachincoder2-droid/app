package defpackage;

/* JADX INFO: renamed from: yp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9359yp2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ E92 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ C6685or T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC0555Fi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9359yp2(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, float f, C6685or c6685or, float f2, JN jn) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = e92;
        this.R = j;
        this.S = f;
        this.T = c6685or;
        this.U = f2;
        this.V = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        int iIntValue = ((Number) obj2).intValue() & 3;
        UG2 ug2 = UG2.a;
        if (iIntValue == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            long jD = AbstractC0169Bp2.d(this.R, this.S, c7639sQ);
            float fC = ((GY) c7639sQ.l(CQ.f)).C(this.U);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC2456Xp2.a(AbstractC5673l42.b(AbstractC0169Bp2.c(this.P, this.Q, jD, this.T, fC), false, C0653Gg2.t0), ug2, new C9091xp2(2, null));
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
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
            this.V.j(c7639sQ, 0);
            c7639sQ.r(true);
        }
        return ug2;
    }
}
