package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: Ah1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0032Ah1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ C6343na2 R;
    public final /* synthetic */ C2505Yc S;
    public final /* synthetic */ WU T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ InterfaceC3170bi1 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ E92 X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ InterfaceC0555Fi0 b0;
    public final /* synthetic */ InterfaceC0555Fi0 c0;
    public final /* synthetic */ InterfaceC0659Gi0 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0032Ah1(long j, InterfaceC0035Ai0 interfaceC0035Ai0, C6343na2 c6343na2, C2505Yc c2505Yc, C3639dU c3639dU, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, float f, E92 e92, long j2, long j3, float f2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, JN jn) {
        super(2);
        this.P = j;
        this.Q = interfaceC0035Ai0;
        this.R = c6343na2;
        this.S = c2505Yc;
        this.T = c3639dU;
        this.U = interfaceC0139Bi0;
        this.V = interfaceC3170bi1;
        this.W = f;
        this.X = e92;
        this.Y = j2;
        this.Z = j3;
        this.a0 = f2;
        this.b0 = interfaceC0555Fi0;
        this.c0 = interfaceC0555Fi1;
        this.d0 = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(Dg3.h(d.c), false, C1371Ne1.W);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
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
            C6343na2 c6343na2 = this.R;
            boolean z = ((EnumC6611oa2) ((RY) c6343na2.c.h).getValue()) != EnumC6611oa2.O;
            long j = this.P;
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
            AbstractC1383Nh1.c(j, interfaceC0035Ai0, z, c7639sQ, 0);
            AbstractC1383Nh1.b(this.S, (C3639dU) this.T, interfaceC0035Ai0, this.U, this.V, c6343na2, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, (JN) this.d0, c7639sQ, 70, 0);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
