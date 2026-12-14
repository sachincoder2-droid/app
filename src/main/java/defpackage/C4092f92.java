package defpackage;

/* JADX INFO: renamed from: f92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4092f92 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4092f92(boolean z, JN jn, C1591Ph1 c1591Ph1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = z;
        this.R = jn;
        this.S = c1591Ph1;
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
                AbstractC5312ji3.i(this.Q, (JN) this.R, (C1591Ph1) this.S, c7639sQ, iE);
                break;
            case 1:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC5312ji3.p(this.Q, (JN) this.R, (C1591Ph1) this.S, c7639sQ, iE2);
                break;
            default:
                int iE3 = Gf3.e(this.T | 1);
                AbstractC3137bb3.j(this.Q, this.S, (JN) this.R, c7639sQ, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4092f92(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, int i) {
        super(2);
        this.P = 2;
        this.Q = z;
        this.S = interfaceC0035Ai0;
        this.R = jn;
        this.T = i;
    }
}
