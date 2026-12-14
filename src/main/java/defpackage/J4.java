package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J4 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J4(boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2, boolean z3, int i, int i2) {
        super(2);
        this.P = z;
        this.Q = interfaceC0139Bi0;
        this.R = z2;
        this.S = z3;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        boolean z = this.R;
        boolean z2 = this.S;
        L83.n(this.P, this.Q, z, z2, (C7639sQ) obj, iE, this.U);
        return UG2.a;
    }
}
