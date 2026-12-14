package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CK0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0659Gi0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CK0(JN jn, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = jn;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC6647oh3.a((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                AbstractC9647zu2.a((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                We3.c((JN) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
