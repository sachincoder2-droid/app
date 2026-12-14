package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C01 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6986pz0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C01(C6986pz0 c6986pz0, String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, long j, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c6986pz0;
        this.R = str;
        this.S = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.U = z;
        this.V = j;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.W | 1);
                long j = this.V;
                AbstractC8746wY2.a(iE, j, (C7639sQ) obj, this.S, this.Q, this.T, this.R, this.U);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.S;
                InterfaceC3170bi1 interfaceC3170bi1 = this.T;
                AbstractC3248c11.b(iE2, this.V, (C7639sQ) obj, interfaceC0035Ai0, this.Q, interfaceC3170bi1, this.R, this.U);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.W | 1);
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.S;
                InterfaceC3170bi1 interfaceC3170bi2 = this.T;
                AbstractC3248c11.b(iE3, this.V, (C7639sQ) obj, interfaceC0035Ai1, this.Q, interfaceC3170bi2, this.R, this.U);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C01(InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, String str, boolean z, long j, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.P = 0;
        this.T = interfaceC3170bi1;
        this.Q = c6986pz0;
        this.R = str;
        this.U = z;
        this.V = j;
        this.S = interfaceC0035Ai0;
        this.W = i;
    }
}
