package defpackage;

/* JADX INFO: renamed from: df, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3688df extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ ZA2 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ InterfaceC0659Gi0 T;
    public final /* synthetic */ float U;
    public final /* synthetic */ UU2 V;
    public final /* synthetic */ OC2 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3688df(InterfaceC3170bi1 interfaceC3170bi1, JN jn, ZA2 za2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, float f, UU2 uu2, OC2 oc2, int i) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = jn;
        this.R = za2;
        this.S = interfaceC0555Fi0;
        this.T = interfaceC0659Gi0;
        this.U = f;
        this.V = uu2;
        this.W = oc2;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        OC2 oc2 = this.W;
        JN jn = (JN) this.Q;
        Cif.b(this.P, jn, this.R, this.S, this.T, this.U, this.V, oc2, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
