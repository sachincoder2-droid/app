package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D80 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ I80 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ X02 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ E92 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ float X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ C6685or Z;
    public final /* synthetic */ InterfaceC0659Gi0 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D80(I80 i80, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, X02 x02, boolean z2, E92 e92, long j, float f, float f2, C6685or c6685or, JN jn, int i, int i2) {
        super(2);
        this.P = i80;
        this.Q = z;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC3170bi1;
        this.T = x02;
        this.U = z2;
        this.V = e92;
        this.W = j;
        this.X = f;
        this.Y = f2;
        this.Z = c6685or;
        this.a0 = jn;
        this.b0 = i;
        this.c0 = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.b0 | 1);
        int iE2 = Gf3.e(this.c0);
        float f = this.Y;
        JN jn = (JN) this.a0;
        this.P.a(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, f, this.Z, jn, (C7639sQ) obj, iE, iE2);
        return UG2.a;
    }
}
