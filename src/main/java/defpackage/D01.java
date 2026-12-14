package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D01 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D01(String str, long j, BZ0 bz0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = j;
        this.S = bz0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                String str = this.Q;
                BZ0 bz0 = (BZ0) this.S;
                AbstractC8746wY2.e(str, this.R, bz0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                String str2 = this.Q;
                BZ0 bz1 = (BZ0) this.S;
                AbstractC8746wY2.e(str2, this.R, bz1, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
