package defpackage;

/* JADX INFO: renamed from: kf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5563kf1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ C7195qk1 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ X02 S;
    public final /* synthetic */ E92 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;
    public final /* synthetic */ C6685or X;
    public final /* synthetic */ InterfaceC0659Gi0 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5563kf1(InterfaceC3170bi1 interfaceC3170bi1, C7195qk1 c7195qk1, InterfaceC6123mk1 interfaceC6123mk1, X02 x02, E92 e92, long j, float f, float f2, C6685or c6685or, JN jn, int i) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = c7195qk1;
        this.R = interfaceC6123mk1;
        this.S = x02;
        this.T = e92;
        this.U = j;
        this.V = f;
        this.W = f2;
        this.X = c6685or;
        this.Y = jn;
        this.Z = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Z | 1);
        float f = this.W;
        JN jn = (JN) this.Y;
        AbstractC5831lf1.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, f, this.X, jn, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
