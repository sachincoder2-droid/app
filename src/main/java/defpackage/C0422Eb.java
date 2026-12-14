package defpackage;

/* JADX INFO: renamed from: Eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0422Eb extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ X02 T;
    public final /* synthetic */ KJ1 U;
    public final /* synthetic */ E92 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ float X;
    public final /* synthetic */ float Y;
    public final /* synthetic */ C6685or Z;
    public final /* synthetic */ InterfaceC0659Gi0 a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422Eb(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, long j, X02 x02, KJ1 kj1, E92 e92, long j2, float f, float f2, C6685or c6685or, JN jn, int i, int i2, int i3) {
        super(2);
        this.P = z;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.S = j;
        this.T = x02;
        this.U = kj1;
        this.V = e92;
        this.W = j2;
        this.X = f;
        this.Y = f2;
        this.Z = c6685or;
        this.a0 = jn;
        this.b0 = i;
        this.c0 = i2;
        this.d0 = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.b0 | 1);
        int iE2 = Gf3.e(this.c0);
        int i = this.d0;
        JN jn = (JN) this.a0;
        AbstractC0630Gb.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, jn, (C7639sQ) obj, iE, iE2, i);
        return UG2.a;
    }
}
