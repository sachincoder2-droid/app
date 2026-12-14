package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ float Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WH(float f, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2) {
        super(2);
        this.Q = f;
        this.T = interfaceC3170bi1;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                ZH.g(this.Q, (InterfaceC3170bi1) this.T, c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
            default:
                int iE = Gf3.e(this.R | 1);
                AbstractC5312ji3.c((C8715wR) this.T, this.Q, c7639sQ, iE, this.S);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WH(C8715wR c8715wR, float f, int i, int i2) {
        super(2);
        this.T = c8715wR;
        this.Q = f;
        this.R = i;
        this.S = i2;
    }
}
