package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BH extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0555Fi0 S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ E92 X;
    public final /* synthetic */ J22 Y;
    public final /* synthetic */ M22 Z;
    public final /* synthetic */ C6685or a0;
    public final /* synthetic */ C1703Qj1 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BH(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, JN jn, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, E92 e92, J22 j22, M22 m22, C6685or c6685or, C1703Qj1 c1703Qj1, int i, int i2, int i3, int i4) {
        super(2);
        this.P = i4;
        this.Q = z;
        this.R = interfaceC0035Ai0;
        this.S = jn;
        this.T = interfaceC3170bi1;
        this.U = z2;
        this.V = interfaceC0555Fi0;
        this.W = interfaceC0555Fi1;
        this.X = e92;
        this.Y = j22;
        this.Z = m22;
        this.a0 = c6685or;
        this.b0 = c1703Qj1;
        this.c0 = i;
        this.d0 = i2;
        this.e0 = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.c0 | 1);
                int iE2 = Gf3.e(this.d0);
                int i = this.e0;
                IH.d(this.Q, this.R, (JN) this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, c7639sQ, iE, iE2, i);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.c0 | 1);
                int iE4 = Gf3.e(this.d0);
                int i2 = this.e0;
                IH.d(this.Q, this.R, (JN) this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, c7639sQ, iE3, iE4, i2);
                break;
        }
        return UG2.a;
    }
}
