package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MY0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MY0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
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
                AbstractC8331v01.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                int iE = Gf3.e(this.S | 1);
                AbstractC8331v01.i(this.Q, (C5801lZ0) this.R, c7639sQ, iE);
                break;
            case 2:
                AbstractC8373v83.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 3:
                AbstractC5693l82.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 4:
                WW.a(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 5:
                AbstractC9647zu2.c(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                AbstractC9647zu2.d(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
