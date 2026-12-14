package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J82 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J82(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z2, JN jn, int i, int i2) {
        super(2);
        this.P = 2;
        this.Q = z;
        this.T = interfaceC0035Ai0;
        this.R = z2;
        this.S = jn;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.S;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.T;
                AbstractC4510gi3.d(this.Q, this.R, interfaceC3170bi1, interfaceC0035Ai0, (C7639sQ) obj, iE, this.V);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                InterfaceC3170bi1 interfaceC3170bi2 = (InterfaceC3170bi1) this.S;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.T;
                AbstractC4510gi3.d(this.Q, this.R, interfaceC3170bi2, interfaceC0035Ai1, (C7639sQ) obj, iE2, this.V);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.U | 1);
                boolean z = this.R;
                JN jn = (JN) ((InterfaceC0555Fi0) this.S);
                MD1.d(this.Q, this.T, z, jn, (C7639sQ) obj, iE3, this.V);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J82(boolean z, boolean z2, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = z;
        this.R = z2;
        this.S = interfaceC3170bi1;
        this.T = interfaceC0035Ai0;
        this.U = i;
        this.V = i2;
    }
}
