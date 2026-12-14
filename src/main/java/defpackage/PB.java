package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PB extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FW1 Q;
    public final /* synthetic */ C5730lH1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PB(FW1 fw1, C5730lH1 c5730lH1, String str, boolean z, boolean z2, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = fw1;
        this.R = c5730lH1;
        this.S = str;
        this.T = z;
        this.U = z2;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.V | 1);
                boolean z = this.T;
                boolean z2 = this.U;
                AbstractC9589zg3.a(this.Q, this.R, this.S, z, z2, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.V | 1);
                boolean z3 = this.T;
                boolean z4 = this.U;
                AbstractC9589zg3.a(this.Q, this.R, this.S, z3, z4, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.V | 1);
                boolean z5 = this.T;
                boolean z6 = this.U;
                AbstractC7455ri3.a(this.Q, this.R, this.S, z5, z6, (C7639sQ) obj, iE3);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.V | 1);
                boolean z7 = this.T;
                boolean z8 = this.U;
                AbstractC7455ri3.a(this.Q, this.R, this.S, z7, z8, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }
}
