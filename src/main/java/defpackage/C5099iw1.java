package defpackage;

/* JADX INFO: renamed from: iw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5099iw1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC9234yM2 S;
    public final /* synthetic */ C1703Qj1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ InterfaceC0555Fi0 X;
    public final /* synthetic */ InterfaceC0555Fi0 Y;
    public final /* synthetic */ InterfaceC0555Fi0 Z;
    public final /* synthetic */ InterfaceC0555Fi0 a0;
    public final /* synthetic */ InterfaceC0555Fi0 b0;
    public final /* synthetic */ C1041Jz2 c0;
    public final /* synthetic */ E92 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5099iw1(String str, boolean z, boolean z2, InterfaceC9234yM2 interfaceC9234yM2, C1703Qj1 c1703Qj1, boolean z3, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, InterfaceC0555Fi0 interfaceC0555Fi4, InterfaceC0555Fi0 interfaceC0555Fi5, InterfaceC0555Fi0 interfaceC0555Fi6, C1041Jz2 c1041Jz2, E92 e92) {
        super(3);
        this.P = str;
        this.Q = z;
        this.R = z2;
        this.S = interfaceC9234yM2;
        this.T = c1703Qj1;
        this.U = z3;
        this.V = interfaceC0555Fi0;
        this.W = interfaceC0555Fi1;
        this.X = interfaceC0555Fi2;
        this.Y = interfaceC0555Fi3;
        this.Z = interfaceC0555Fi4;
        this.a0 = interfaceC0555Fi5;
        this.b0 = interfaceC0555Fi6;
        this.c0 = c1041Jz2;
        this.d0 = e92;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0555Fi0 interfaceC0555Fi0 = (InterfaceC0555Fi0) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= c7639sQ.i(interfaceC0555Fi0) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C4565gw1 c4565gw1 = C4565gw1.a;
            E92 e92 = this.d0;
            boolean z = this.Q;
            boolean z2 = this.U;
            C1703Qj1 c1703Qj1 = this.T;
            C1041Jz2 c1041Jz2 = this.c0;
            JN jnM = ZF2.m(2108828640, c7639sQ, new C4833hw1(z, z2, c1703Qj1, c1041Jz2, e92));
            c4565gw1.b((i << 3) & 112, 14155776, c7639sQ, interfaceC0555Fi0, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, jnM, c1703Qj1, null, c1041Jz2, this.S, this.P, z, this.R, z2);
        }
        return UG2.a;
    }
}
