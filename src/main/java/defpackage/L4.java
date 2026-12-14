package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class L4 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ L4(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = z;
        this.R = interfaceC0035Ai0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                L83.g(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                int iE = Gf3.e(this.S | 1);
                Za3.a(this.Q, (C5533kZ0) this.R, c7639sQ, iE);
                break;
            case 2:
                int iE2 = Gf3.e(this.S | 1);
                Za3.a(this.Q, (C5533kZ0) this.R, c7639sQ, iE2);
                break;
            case 3:
                int iE3 = Gf3.e(this.S | 1);
                AbstractC6190n03.j(this.Q, (C7304r91) this.R, c7639sQ, iE3);
                break;
            default:
                int iE4 = Gf3.e(this.S | 1);
                AbstractC8051tx2.g(this.Q, (C3557d92) this.R, c7639sQ, iE4);
                break;
        }
        return UG2.a;
    }
}
