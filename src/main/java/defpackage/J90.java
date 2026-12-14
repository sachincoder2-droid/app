package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J90 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC5008ib0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ J90(InterfaceC5008ib0 interfaceC5008ib0, HH0 hh0, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = interfaceC5008ib0;
        this.R = (InterfaceC0035Ai0) hh0;
        this.S = interfaceC0035Ai0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                M90.f(this.Q, (E0) this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
            default:
                S32.c(this.Q, (DV0) this.R, this.S, c7639sQ, Gf3.e(this.T | 1));
                break;
        }
        return UG2.a;
    }
}
