package defpackage;

/* JADX INFO: renamed from: Nv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1439Nv1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EnumC0400Dv1 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ EnumC5004ia1 R;
    public final /* synthetic */ float S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ EnumC1543Ov1 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ C1647Pv1 Y;
    public final /* synthetic */ C3752du0 Z;
    public final /* synthetic */ InterfaceC3170bi1 a0;
    public final /* synthetic */ InterfaceC0035Ai0 b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ int e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1439Nv1(EnumC0400Dv1 enumC0400Dv1, String str, EnumC5004ia1 enumC5004ia1, float f, long j, long j2, boolean z, EnumC1543Ov1 enumC1543Ov1, boolean z2, C1647Pv1 c1647Pv1, C3752du0 c3752du0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2, int i3) {
        super(2);
        this.P = enumC0400Dv1;
        this.Q = str;
        this.R = enumC5004ia1;
        this.S = f;
        this.T = j;
        this.U = j2;
        this.V = z;
        this.W = enumC1543Ov1;
        this.X = z2;
        this.Y = c1647Pv1;
        this.Z = c3752du0;
        this.a0 = interfaceC3170bi1;
        this.b0 = interfaceC0035Ai0;
        this.c0 = i;
        this.d0 = i2;
        this.e0 = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.c0 | 1);
        int iE2 = Gf3.e(this.d0);
        InterfaceC3170bi1 interfaceC3170bi1 = this.a0;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.b0;
        Z93.b(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC3170bi1, interfaceC0035Ai0, (C7639sQ) obj, iE, iE2, this.e0);
        return UG2.a;
    }
}
