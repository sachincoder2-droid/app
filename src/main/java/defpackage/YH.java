package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ InterfaceC0347Di0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YH(boolean z, InterfaceC0347Di0 interfaceC0347Di0, boolean z2, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = z;
        this.T = interfaceC0347Di0;
        this.R = z2;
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
                ZH.j(this.Q, (InterfaceC0139Bi0) this.T, this.R, c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.S | 1);
                MD1.b(this.Q, (InterfaceC0555Fi0) this.T, this.R, c7639sQ, iE2);
                break;
        }
        return UG2.a;
    }
}
