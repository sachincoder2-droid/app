package defpackage;

/* JADX INFO: renamed from: e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3781e1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3781e1(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = interfaceC0035Ai0;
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
                int iE = Gf3.e(this.S | 1);
                AbstractC4088f83.a((C5533kZ0) this.Q, this.R, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.S | 1);
                AbstractC8492vb3.b((TZ0) this.Q, this.R, c7639sQ, iE2);
                break;
            default:
                AbstractC1618Po0.f(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
