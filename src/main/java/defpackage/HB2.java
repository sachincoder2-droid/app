package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HB2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ EnumC3872eL1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HB2(EnumC3872eL1 enumC3872eL1, String str, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = enumC3872eL1;
        this.R = str;
        this.S = interfaceC3170bi1;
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
                AbstractC5813lb3.a(this.Q, this.R, this.S, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC5813lb3.a(this.Q, this.R, this.S, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
