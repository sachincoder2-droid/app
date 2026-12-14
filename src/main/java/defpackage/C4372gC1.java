package defpackage;

/* JADX INFO: renamed from: gC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4372gC1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EnumC4104fC1 P;
    public final /* synthetic */ EnumC5004ia1 Q;
    public final /* synthetic */ EnumC6382ni1 R;
    public final /* synthetic */ float S;
    public final /* synthetic */ long T;
    public final /* synthetic */ EnumC0400Dv1 U;
    public final /* synthetic */ EnumC1543Ov1 V;
    public final /* synthetic */ C3752du0 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4372gC1(EnumC4104fC1 enumC4104fC1, EnumC5004ia1 enumC5004ia1, EnumC6382ni1 enumC6382ni1, float f, long j, EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, C3752du0 c3752du0, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.P = enumC4104fC1;
        this.Q = enumC5004ia1;
        this.R = enumC6382ni1;
        this.S = f;
        this.T = j;
        this.U = enumC0400Dv1;
        this.V = enumC1543Ov1;
        this.W = c3752du0;
        this.X = z;
        this.Y = interfaceC0035Ai0;
        this.Z = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Z | 1);
        EnumC1543Ov1 enumC1543Ov1 = this.V;
        C3752du0 c3752du0 = this.W;
        AbstractC4207fb3.e(this.P, this.Q, this.R, this.S, this.T, this.U, enumC1543Ov1, c3752du0, this.X, this.Y, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
