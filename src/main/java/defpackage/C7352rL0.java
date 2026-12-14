package defpackage;

/* JADX INFO: renamed from: rL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7352rL0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7352rL0(int i, int i2, String str, String str2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = str2;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                FL0.d(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                FL0.d(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 2:
                AbstractC5257jX0.g(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 3:
                AbstractC5257jX0.l(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 4:
                AbstractC5257jX0.l(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 5:
                AbstractC7482rp1.c(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 6:
                Ye3.c(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 7:
                AbstractC9647zu2.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                We3.e(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
