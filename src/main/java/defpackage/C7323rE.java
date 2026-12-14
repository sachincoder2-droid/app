package defpackage;

/* JADX INFO: renamed from: rE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7323rE extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7323rE(C3315cG c3315cG, FW1 fw1, C5730lH1 c5730lH1, String str, boolean z, boolean z2, int i) {
        super(2);
        this.P = 1;
        this.T = c3315cG;
        this.U = fw1;
        this.V = c5730lH1;
        this.W = str;
        this.Q = z;
        this.R = z2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.U;
                boolean z = this.R;
                AbstractC7591sE.a(this.Q, (InterfaceC0139Bi0) this.T, interfaceC3170bi1, z, (C6788pE) this.V, (C1703Qj1) this.W, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.S | 1);
                boolean z2 = this.Q;
                boolean z3 = this.R;
                AbstractC6086mc3.h((C3315cG) this.T, (FW1) this.U, (C5730lH1) this.V, (String) this.W, z2, z3, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.S | 1);
                boolean z4 = this.R;
                C2552Yn2 c2552Yn2 = (C2552Yn2) ((InterfaceC0035Ai0) this.T);
                MN1.a(this.Q, c2552Yn2, (InterfaceC3170bi1) this.U, z4, (LN1) this.V, (C1703Qj1) this.W, (C7639sQ) obj, iE3);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.S | 1);
                JN jn = (JN) ((InterfaceC0555Fi0) this.U);
                C1591Ph1 c1591Ph1 = (C1591Ph1) ((InterfaceC0035Ai0) this.V);
                C1591Ph1 c1591Ph2 = (C1591Ph1) ((InterfaceC0035Ai0) this.W);
                AbstractC5312ji3.n((S72) this.T, this.Q, this.R, jn, c1591Ph1, c1591Ph2, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7323rE(S72 s72, boolean z, boolean z2, JN jn, C1591Ph1 c1591Ph1, C1591Ph1 c1591Ph2, int i) {
        super(2);
        this.P = 3;
        this.T = s72;
        this.Q = z;
        this.R = z2;
        this.U = jn;
        this.V = c1591Ph1;
        this.W = c1591Ph2;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7323rE(boolean z, InterfaceC0347Di0 interfaceC0347Di0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, Object obj, C1703Qj1 c1703Qj1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = z;
        this.T = interfaceC0347Di0;
        this.U = interfaceC3170bi1;
        this.R = z2;
        this.V = obj;
        this.W = c1703Qj1;
        this.S = i;
    }
}
