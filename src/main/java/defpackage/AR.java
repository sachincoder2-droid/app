package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AR extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AR(String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = z;
        this.S = interfaceC0035Ai0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.T | 1);
                AbstractC5312ji3.j(this.Q, this.R, this.S, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC5297jf3.e(this.Q, this.R, this.S, c7639sQ, iE2);
                break;
            case 2:
                int iE3 = Gf3.e(this.T | 1);
                AbstractC8331v01.g(this.Q, this.R, (C5801lZ0) this.S, c7639sQ, iE3);
                break;
            case 3:
                int iE4 = Gf3.e(this.T | 1);
                D63.g(this.Q, this.R, this.S, c7639sQ, iE4);
                break;
            case 4:
                int iE5 = Gf3.e(this.T | 1);
                AbstractC3137bb3.i(this.Q, this.R, this.S, c7639sQ, iE5);
                break;
            default:
                int iE6 = Gf3.e(this.T | 1);
                AbstractC6827pN2.e(this.Q, this.R, this.S, c7639sQ, iE6);
                break;
        }
        return UG2.a;
    }
}
