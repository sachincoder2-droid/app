package defpackage;

import androidx.compose.material3.a;

/* JADX INFO: renamed from: Jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1006Jr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1006Jr(C7599sG c7599sG, boolean z, boolean z2, int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(2);
        this.S = c7599sG;
        this.Q = z;
        this.R = z2;
        this.T = i;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    c7639sQ.b0(1639506841);
                    InterfaceC0555Fi0 interfaceC0555Fi0 = this.S;
                    boolean zG = c7639sQ.g(interfaceC0555Fi0);
                    boolean z = this.Q;
                    boolean zH = zG | c7639sQ.h(z);
                    Object objQ = c7639sQ.Q();
                    if (zH || objQ == C6300nQ.a) {
                        objQ = new C0902Ir((C7599sG) interfaceC0555Fi0, this.Q, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W);
                        c7639sQ.l0(objQ);
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                    boolean z2 = false;
                    c7639sQ.r(false);
                    if (!this.R && this.T == 0 && AbstractC2894ag3.b((String) ((InterfaceC6123mk1) this.X).getValue(), (String) ((InterfaceC6123mk1) this.V).getValue()) && (z || ((String) ((InterfaceC6123mk1) this.U).getValue()).length() > 0)) {
                        z2 = true;
                    }
                    AbstractC6905pf3.c(interfaceC0035Ai0, null, z2, null, null, null, null, null, null, AbstractC3080bO.j, c7639sQ, 805306368, 506);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                InterfaceC0555Fi0 interfaceC0555Fi1 = this.S;
                C1703Qj1 c1703Qj1 = (C1703Qj1) this.W;
                a.b((InterfaceC3170bi1) this.U, this.Q, this.R, (C4810hq2) this.V, interfaceC0555Fi1, c1703Qj1, (E92) this.X, (C7639sQ) obj, iE);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1006Jr(InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, C4810hq2 c4810hq2, InterfaceC0555Fi0 interfaceC0555Fi0, C1703Qj1 c1703Qj1, E92 e92, int i) {
        super(2);
        this.U = interfaceC3170bi1;
        this.Q = z;
        this.R = z2;
        this.V = c4810hq2;
        this.S = interfaceC0555Fi0;
        this.W = c1703Qj1;
        this.X = e92;
        this.T = i;
    }
}
