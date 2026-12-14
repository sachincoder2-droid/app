package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DS extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DS(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, int i, int i2) {
        super(2);
        this.U = interfaceC0035Ai0;
        this.R = interfaceC0139Bi0;
        this.Q = z;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.R;
                boolean z = this.Q;
                AbstractC6384ni3.a((InterfaceC0035Ai0) this.U, interfaceC0139Bi0, z, (C7639sQ) obj, iE, this.T);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.S | 1);
                InterfaceC0139Bi0 interfaceC0139Bi1 = this.R;
                AbstractC5312ji3.f(this.Q, (EnumC9642zt1) this.U, interfaceC0139Bi1, (C7639sQ) obj, iE2, this.T);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DS(boolean z, EnumC9642zt1 enumC9642zt1, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.Q = z;
        this.U = enumC9642zt1;
        this.R = interfaceC0139Bi0;
        this.S = i;
        this.T = i2;
    }
}
