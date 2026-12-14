package defpackage;

/* JADX INFO: renamed from: em1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3989em1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3454cm1 Q;
    public final /* synthetic */ C2647Zl1 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ X8 T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC0139Bi0 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3989em1(C3454cm1 c3454cm1, C2647Zl1 c2647Zl1, InterfaceC3170bi1 interfaceC3170bi1, X8 x8, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC0139Bi0 interfaceC0139Bi2, InterfaceC0139Bi0 interfaceC0139Bi3, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c3454cm1;
        this.R = c2647Zl1;
        this.S = interfaceC3170bi1;
        this.T = x8;
        this.U = interfaceC0139Bi0;
        this.V = interfaceC0139Bi1;
        this.W = interfaceC0139Bi2;
        this.X = interfaceC0139Bi3;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Y | 1);
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.U;
                InterfaceC0139Bi0 interfaceC0139Bi1 = this.V;
                U63.c(this.Q, this.R, this.S, this.T, interfaceC0139Bi0, interfaceC0139Bi1, this.W, this.X, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.Y | 1);
                InterfaceC0139Bi0 interfaceC0139Bi2 = this.U;
                InterfaceC0139Bi0 interfaceC0139Bi3 = this.V;
                U63.c(this.Q, this.R, this.S, this.T, interfaceC0139Bi2, interfaceC0139Bi3, this.W, this.X, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.Y | 1);
                InterfaceC0139Bi0 interfaceC0139Bi4 = this.U;
                InterfaceC0139Bi0 interfaceC0139Bi5 = this.V;
                U63.c(this.Q, this.R, this.S, this.T, interfaceC0139Bi4, interfaceC0139Bi5, this.W, this.X, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }
}
