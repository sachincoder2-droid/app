package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C00 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ float Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C00(float f, InterfaceC3170bi1 interfaceC3170bi1, long j, int i, int i2) {
        super(2);
        this.Q = f;
        this.R = interfaceC3170bi1;
        this.S = j;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.T | 1);
                AbstractC5927m13.a(this.Q, iE, this.U, this.S, c7639sQ, (InterfaceC3170bi1) this.R);
                break;
            case 1:
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.R;
                AbstractC7956tb3.k(this.Q, iE2, this.U, this.S, c7639sQ, interfaceC3170bi1);
                break;
            default:
                int iE3 = Gf3.e(this.T | 1);
                AbstractC2904ai3.c((C6986pz0) this.R, this.S, this.Q, c7639sQ, iE3, this.U);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C00(C6986pz0 c6986pz0, long j, float f, int i, int i2) {
        super(2);
        this.R = c6986pz0;
        this.S = j;
        this.Q = f;
        this.T = i;
        this.U = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C00(InterfaceC3170bi1 interfaceC3170bi1, float f, long j, int i, int i2) {
        super(2);
        this.R = interfaceC3170bi1;
        this.Q = f;
        this.S = j;
        this.T = i;
        this.U = i2;
    }
}
