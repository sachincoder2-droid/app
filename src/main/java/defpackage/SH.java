package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6986pz0 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ float U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SH(C6986pz0 c6986pz0, float f, float f2, boolean z, boolean z2, float f3, int i, int i2) {
        super(2);
        this.P = c6986pz0;
        this.Q = f;
        this.R = f2;
        this.S = z;
        this.T = z2;
        this.U = f3;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        boolean z = this.T;
        float f = this.U;
        ZH.c(this.P, this.Q, this.R, this.S, z, f, (C7639sQ) obj, iE, this.W);
        return UG2.a;
    }
}
