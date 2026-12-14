package defpackage;

/* JADX INFO: renamed from: do0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3728do0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3728do0(int i, int i2, InterfaceC3170bi1 interfaceC3170bi1, String str) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = interfaceC3170bi1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC6885pb3.d(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 1:
                AbstractC8492vb3.h(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 2:
                AbstractC1618Po0.g(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 3:
                AbstractC4191fY0.d(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 4:
                AbstractC4191fY0.d(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 5:
                AbstractC7534s13.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                AbstractC5813lb3.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
