package defpackage;

/* JADX INFO: renamed from: Jv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1024Jv1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EnumC0400Dv1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ EnumC1543Ov1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ C3752du0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1024Jv1(EnumC0400Dv1 enumC0400Dv1, boolean z, EnumC1543Ov1 enumC1543Ov1, long j, long j2, C3752du0 c3752du0, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.P = enumC0400Dv1;
        this.Q = z;
        this.R = enumC1543Ov1;
        this.S = j;
        this.T = j2;
        this.U = c3752du0;
        this.V = interfaceC0035Ai0;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        C3752du0 c3752du0 = this.U;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.V;
        AbstractC1128Kv1.h(this.P, this.Q, this.R, this.S, this.T, c3752du0, interfaceC0035Ai0, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
