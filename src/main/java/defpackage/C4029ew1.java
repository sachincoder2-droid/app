package defpackage;

/* JADX INFO: renamed from: ew1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4029ew1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4565gw1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C1703Qj1 S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ C1041Jz2 U;
    public final /* synthetic */ E92 V;
    public final /* synthetic */ float W;
    public final /* synthetic */ float X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4029ew1(C4565gw1 c4565gw1, boolean z, boolean z2, C1703Qj1 c1703Qj1, InterfaceC3170bi1 interfaceC3170bi1, C1041Jz2 c1041Jz2, E92 e92, float f, float f2, int i, int i2) {
        super(2);
        this.P = c4565gw1;
        this.Q = z;
        this.R = z2;
        this.S = c1703Qj1;
        this.T = interfaceC3170bi1;
        this.U = c1041Jz2;
        this.V = e92;
        this.W = f;
        this.X = f2;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        float f = this.W;
        float f2 = this.X;
        this.P.a(this.Q, this.R, this.S, this.T, this.U, this.V, f, f2, (C7639sQ) obj, iE, this.Z);
        return UG2.a;
    }
}
