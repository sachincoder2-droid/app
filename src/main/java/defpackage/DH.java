package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DH(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.S = j;
        this.T = j2;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                long j = this.S;
                long j2 = this.T;
                IH.e(this.Q, this.R, j, j2, (C7639sQ) obj, iE, this.V);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                long j3 = this.S;
                long j4 = this.T;
                IH.e(this.Q, this.R, j3, j4, (C7639sQ) obj, iE2, this.V);
                break;
        }
        return UG2.a;
    }
}
