package defpackage;

/* JADX INFO: renamed from: nI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6270nI1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3315cG Q;
    public final /* synthetic */ IF R;
    public final /* synthetic */ String S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6270nI1(C3315cG c3315cG, IF r2, String str, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c3315cG;
        this.R = r2;
        this.S = str;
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
                AbstractC6086mc3.g(this.Q, this.R, this.S, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC6086mc3.g(this.Q, this.R, this.S, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
