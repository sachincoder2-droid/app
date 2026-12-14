package defpackage;

/* JADX INFO: renamed from: qo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7210qo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7210qo0(int i, int i2, InterfaceC3170bi1 interfaceC3170bi1, String str) {
        super(2);
        this.P = 1;
        this.Q = i;
        this.R = str;
        this.S = interfaceC3170bi1;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.Q | 1);
                String str = this.R;
                AbstractC7420rb3.g(iE, this.T, c7639sQ, this.S, str);
                break;
            case 1:
                AbstractC4624h83.b(this.Q, Gf3.e(this.T | 1), c7639sQ, this.S, this.R);
                break;
            case 2:
                int iE2 = Gf3.e(this.Q | 1);
                String str2 = this.R;
                AbstractC2904ai3.b(iE2, this.T, c7639sQ, this.S, str2);
                break;
            default:
                int iE3 = Gf3.e(this.Q | 1);
                String str3 = this.R;
                AbstractC2904ai3.b(iE3, this.T, c7639sQ, this.S, str3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7210qo0(String str, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.R = str;
        this.S = interfaceC3170bi1;
        this.Q = i;
        this.T = i2;
    }
}
