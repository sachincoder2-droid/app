package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ E92 R;
    public final /* synthetic */ DA S;
    public final /* synthetic */ EA T;
    public final /* synthetic */ C6685or U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EH(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, DA da, EA ea, C6685or c6685or, JN jn, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = interfaceC3170bi1;
        this.R = e92;
        this.S = da;
        this.T = ea;
        this.U = c6685or;
        this.V = jn;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.W | 1);
                int i = this.X;
                JN jn = (JN) this.V;
                IH.f(this.Q, this.R, this.S, this.T, this.U, jn, (C7639sQ) obj, iE, i);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                int i2 = this.X;
                JN jn2 = (JN) this.V;
                IH.f(this.Q, this.R, this.S, this.T, this.U, jn2, (C7639sQ) obj, iE2, i2);
                break;
        }
        return UG2.a;
    }
}
