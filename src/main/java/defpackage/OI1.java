package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OI1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ HF1 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OI1(HF1 hf1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = hf1;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC0035Ai1;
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
                AbstractC6622oc3.a(this.Q, this.R, this.S, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC6622oc3.a(this.Q, this.R, this.S, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
