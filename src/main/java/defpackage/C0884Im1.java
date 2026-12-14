package defpackage;

/* JADX INFO: renamed from: Im1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0884Im1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ EnumC5004ia1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ EnumC0400Dv1 U;
    public final /* synthetic */ EnumC1543Ov1 V;
    public final /* synthetic */ C3752du0 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ InterfaceC3170bi1 Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;
    public final /* synthetic */ int a0;
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0884Im1(String str, EnumC5004ia1 enumC5004ia1, float f, long j, long j2, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, C3752du0 c3752du0, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = str;
        this.Q = enumC5004ia1;
        this.R = f;
        this.S = j;
        this.T = j2;
        this.U = enumC0400Dv1;
        this.V = enumC1543Ov1;
        this.W = c3752du0;
        this.X = z;
        this.Y = interfaceC3170bi1;
        this.Z = interfaceC0035Ai0;
        this.a0 = i;
        this.b0 = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.a0 | 1);
        int iE2 = Gf3.e(this.b0);
        C3752du0 c3752du0 = this.W;
        boolean z = this.X;
        AbstractC5421k73.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, c3752du0, z, this.Y, this.Z, (C7639sQ) obj, iE, iE2);
        return UG2.a;
    }
}
