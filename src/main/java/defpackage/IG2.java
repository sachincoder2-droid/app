package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IG2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5412k6 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IG2(C5412k6 c5412k6, KF0 kf0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c5412k6;
        this.R = kf0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                AbstractC9301yc3.b(this.Q, (KF0) this.R, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.S | 1);
                AbstractC9301yc3.b(this.Q, (KF0) this.R, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
