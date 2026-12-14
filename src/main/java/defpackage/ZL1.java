package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZL1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0035Ai0 P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZL1(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, int i, float f, InterfaceC0139Bi0 interfaceC0139Bi0, int i2, int i3) {
        super(2);
        this.P = interfaceC0035Ai0;
        this.Q = interfaceC3170bi1;
        this.R = j;
        this.S = j2;
        this.T = i;
        this.U = f;
        this.V = interfaceC0139Bi0;
        this.W = i2;
        this.X = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        float f = this.U;
        InterfaceC0139Bi0 interfaceC0139Bi0 = this.V;
        AbstractC3341cM1.b(this.P, this.Q, this.R, this.S, this.T, f, interfaceC0139Bi0, (C7639sQ) obj, iE, this.X);
        return UG2.a;
    }
}
