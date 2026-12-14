package defpackage;

/* JADX INFO: renamed from: Qf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1688Qf2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FW1 Q;
    public final /* synthetic */ C5730lH1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C5998mH1 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1688Qf2(FW1 fw1, C5730lH1 c5730lH1, String str, C5998mH1 c5998mH1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = fw1;
        this.R = c5730lH1;
        this.S = str;
        this.T = c5998mH1;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                String str = this.S;
                C5998mH1 c5998mH1 = this.T;
                AbstractC7529s03.e(this.Q, this.R, str, c5998mH1, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                String str2 = this.S;
                C5998mH1 c5998mH2 = this.T;
                AbstractC7529s03.e(this.Q, this.R, str2, c5998mH2, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
