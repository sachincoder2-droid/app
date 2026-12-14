package defpackage;

/* JADX INFO: renamed from: bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3153bf extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0555Fi0 P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC0659Gi0 S;
    public final /* synthetic */ float T;
    public final /* synthetic */ UU2 U;
    public final /* synthetic */ OC2 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3153bf(JN jn, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, float f, UU2 uu2, OC2 oc2, int i) {
        super(2);
        this.P = jn;
        this.Q = interfaceC3170bi1;
        this.R = interfaceC0555Fi0;
        this.S = interfaceC0659Gi0;
        this.T = f;
        this.U = uu2;
        this.V = oc2;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        UU2 uu2 = this.U;
        Cif.a((JN) this.P, this.Q, this.R, this.S, this.T, uu2, this.V, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
