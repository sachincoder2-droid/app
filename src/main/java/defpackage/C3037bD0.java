package defpackage;

/* JADX INFO: renamed from: bD0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3037bD0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C1396Nk2 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC3170bi1 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3037bD0(boolean z, boolean z2, C1396Nk2 c1396Nk2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, int i, int i2, int i3) {
        super(2);
        this.P = z;
        this.Q = z2;
        this.R = c1396Nk2;
        this.S = interfaceC0139Bi0;
        this.T = interfaceC0035Ai0;
        this.U = interfaceC0035Ai1;
        this.V = interfaceC3170bi1;
        this.W = i;
        this.X = i2;
        this.Y = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.V;
        int i = this.W;
        AbstractC4911iD0.a(this.P, this.Q, this.R, this.S, this.T, this.U, interfaceC3170bi1, i, (C7639sQ) obj, iE, this.Y);
        return UG2.a;
    }
}
