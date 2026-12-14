package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VA1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ NR1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VA1(NR1 nr1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = nr1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                Xa3.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                Xa3.c(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
