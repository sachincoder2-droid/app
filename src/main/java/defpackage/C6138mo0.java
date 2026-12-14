package defpackage;

/* JADX INFO: renamed from: mo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6138mo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6138mo0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = interfaceC0035Ai0;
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
                AbstractC7420rb3.e(this.Q, (C5533kZ0) this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
            default:
                int iE = Gf3.e(this.T | 1);
                AbstractC4624h83.g(this.Q, this.R, this.S, c7639sQ, iE);
                break;
        }
        return UG2.a;
    }
}
