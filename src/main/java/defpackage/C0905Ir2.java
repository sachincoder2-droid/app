package defpackage;

/* JADX INFO: renamed from: Ir2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0905Ir2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0659Gi0 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0905Ir2(int i, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, float f, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, int i2) {
        super(2);
        this.P = i;
        this.Q = interfaceC3170bi1;
        this.R = j;
        this.S = j2;
        this.T = f;
        this.U = interfaceC0659Gi0;
        this.V = interfaceC0555Fi0;
        this.W = jn;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.U;
        JN jn = (JN) this.W;
        AbstractC1632Pr2.a(this.P, this.Q, this.R, this.S, this.T, interfaceC0659Gi0, this.V, jn, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
