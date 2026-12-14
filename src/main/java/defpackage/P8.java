package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P8 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC0555Fi0 P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ InterfaceC0555Fi0 R;
    public final /* synthetic */ E92 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ float U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ InterfaceC0555Fi0 Y;
    public final /* synthetic */ InterfaceC0555Fi0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P8(InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, E92 e92, long j, float f, long j2, long j3, long j4, InterfaceC0555Fi0 interfaceC0555Fi3, JN jn) {
        super(2);
        this.P = interfaceC0555Fi0;
        this.Q = interfaceC0555Fi1;
        this.R = interfaceC0555Fi2;
        this.S = e92;
        this.T = j;
        this.U = f;
        this.V = j2;
        this.W = j3;
        this.X = j4;
        this.Y = interfaceC0555Fi3;
        this.Z = jn;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = 2;
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            JN jnM = ZF2.m(1163543932, c7639sQ, new J8(this.Y, (JN) this.Z, i));
            int i2 = XZ.a;
            U8.a(jnM, null, this.P, this.Q, this.R, this.S, this.T, this.U, BM.d(26, c7639sQ), this.V, this.W, this.X, c7639sQ, 6, 0);
        }
        return UG2.a;
    }
}
