package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ C6986pz0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RH(InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, String str, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.Q = interfaceC3170bi1;
        this.R = c6986pz0;
        this.S = str;
        this.T = z;
        this.U = interfaceC0035Ai0;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.V | 1);
                C6986pz0 c6986pz0 = this.R;
                boolean z = this.T;
                String str = this.S;
                ZH.b(iE, (C7639sQ) obj, this.U, c6986pz0, this.Q, str, z);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.V | 1);
                boolean z2 = this.T;
                AbstractC8746wY2.c(iE2, (C7639sQ) obj, this.U, this.R, this.Q, this.S, z2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RH(String str, C6986pz0 c6986pz0, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.S = str;
        this.R = c6986pz0;
        this.T = z;
        this.Q = interfaceC3170bi1;
        this.U = interfaceC0035Ai0;
        this.V = i;
    }
}
