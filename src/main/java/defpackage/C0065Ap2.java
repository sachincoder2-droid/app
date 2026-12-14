package defpackage;

import androidx.compose.foundation.selection.b;
import androidx.compose.material3.MinimumInteractiveModifier;

/* JADX INFO: renamed from: Ap2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0065Ap2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ E92 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ C6685or T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C1703Qj1 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ InterfaceC0555Fi0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0065Ap2(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, float f, C6685or c6685or, boolean z, C1703Qj1 c1703Qj1, boolean z2, InterfaceC0035Ai0 interfaceC0035Ai0, float f2, JN jn) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = e92;
        this.R = j;
        this.S = f;
        this.T = c6685or;
        this.U = z;
        this.V = c1703Qj1;
        this.W = z2;
        this.X = interfaceC0035Ai0;
        this.Y = f2;
        this.Z = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C7204qm2 c7204qm2 = AbstractC5709lC0.a;
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC0169Bp2.c(this.P.k(MinimumInteractiveModifier.b), this.Q, AbstractC0169Bp2.d(this.R, this.S, c7639sQ), this.T, ((GY) c7639sQ.l(CQ.f)).C(this.Y));
            InterfaceC2598Yz0 interfaceC2598Yz0B = AbstractC3649dW1.b(false, 0.0f, 0L, c7639sQ, 0, 7);
            InterfaceC3170bi1 interfaceC3170bi1A = b.a(interfaceC3170bi1C, this.U, this.V, interfaceC2598Yz0B, this.W, null, this.X);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, true);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1A);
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
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C2);
            this.Z.j(c7639sQ, 0);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
