package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;

/* JADX INFO: renamed from: zr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9635zr2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C1703Qj1 R;
    public final /* synthetic */ InterfaceC2598Yz0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0659Gi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9635zr2(InterfaceC3170bi1 interfaceC3170bi1, boolean z, C1703Qj1 c1703Qj1, InterfaceC2598Yz0 interfaceC2598Yz0, boolean z2, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = z;
        this.R = c1703Qj1;
        this.S = interfaceC2598Yz0;
        this.T = z2;
        this.U = interfaceC0035Ai0;
        this.V = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C6058mW1 c6058mW1 = new C6058mW1(4);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(b.a(this.P, this.Q, this.R, this.S, this.T, c6058mW1, this.U), 1.0f);
            MM mmA = KM.a(AbstractC8255ui.e, C8289uq0.b0, c7639sQ, 54);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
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
            Ve3.g(c7639sQ, C4962iQ.f, mmA);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            this.V.i(NM.a, c7639sQ, 6);
            c7639sQ.r(true);
        }
        return UG2.a;
    }
}
