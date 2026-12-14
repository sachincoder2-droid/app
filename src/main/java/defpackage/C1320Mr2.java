package defpackage;

/* JADX INFO: renamed from: Mr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1320Mr2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0659Gi0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ X02 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1320Mr2(int i, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, float f, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, X02 x02, int i2) {
        super(2);
        this.P = i;
        this.Q = interfaceC0659Gi0;
        this.R = interfaceC3170bi1;
        this.S = j;
        this.T = j2;
        this.U = f;
        this.V = interfaceC0555Fi0;
        this.W = jn;
        this.X = x02;
        this.Y = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        JN jn = (JN) this.W;
        AbstractC1632Pr2.b(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, jn, this.X, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
