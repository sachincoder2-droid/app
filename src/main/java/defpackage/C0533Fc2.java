package defpackage;

/* JADX INFO: renamed from: Fc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0533Fc2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C0637Gc2 P;
    public final /* synthetic */ C1572Pc2 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C0117Bc2 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ InterfaceC0659Gi0 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ float X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0533Fc2(C0637Gc2 c0637Gc2, C1572Pc2 c1572Pc2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C0117Bc2 c0117Bc2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0659Gi0 interfaceC0659Gi0, float f, float f2, int i) {
        super(2);
        this.P = c0637Gc2;
        this.Q = c1572Pc2;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = c0117Bc2;
        this.U = interfaceC0555Fi0;
        this.V = interfaceC0659Gi0;
        this.W = f;
        this.X = f2;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.U;
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.V;
        this.P.b(this.Q, this.R, this.S, this.T, interfaceC0555Fi0, interfaceC0659Gi0, this.W, this.X, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
