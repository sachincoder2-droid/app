package defpackage;

/* JADX INFO: renamed from: Db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0318Db extends HH0 implements InterfaceC0555Fi0 {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0318Db(InterfaceC3170bi1 interfaceC3170bi1, C7195qk1 c7195qk1, InterfaceC6123mk1 interfaceC6123mk1, X02 x02, E92 e92, long j, float f, float f2, C6685or c6685or, JN jn) {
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
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC5831lf1.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (JN) this.Y, c7639sQ, 384);
        }
        return UG2.a;
    }
}
