package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H4 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ H4(Object obj, boolean z, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.Q = z;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                L83.e((C3724dn) this.S, this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                AbstractC7404rY0.d((C4901iA2) this.S, this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 2:
                AbstractC2331Wk1.g((AbstractC9458zB2) this.S, this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                Y83.b((PO0) this.S, this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
