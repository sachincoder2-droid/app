package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K90 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K90(int i, String str, int i2) {
        super(2);
        this.P = 1;
        this.Q = i;
        this.S = str;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                M90.h((V90) this.S, this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                Dg3.e(this.Q, (String) this.S, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                AbstractC8051tx2.e((ZA2) this.S, c7639sQ, Gf3.e(this.Q | 1), this.R);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K90(Object obj, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.S = obj;
        this.Q = i;
        this.R = i2;
    }
}
