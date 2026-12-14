package defpackage;

/* JADX INFO: renamed from: dx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3766dx2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6172mw2 Q;
    public final /* synthetic */ ZA2 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3766dx2(C6172mw2 c6172mw2, ZA2 za2, boolean z, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c6172mw2;
        this.R = za2;
        this.S = z;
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
                AbstractC8051tx2.k(this.Q, this.R, this.S, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC8051tx2.k(this.Q, this.R, this.S, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
