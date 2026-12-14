package defpackage;

/* JADX INFO: renamed from: ko0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5602ko0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5602ko0(String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, InterfaceC0035Ai0 interfaceC0035Ai1, boolean z2, int i, int i2) {
        super(2);
        this.P = str;
        this.Q = interfaceC0139Bi0;
        this.R = str2;
        this.S = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.U = z;
        this.V = interfaceC0035Ai1;
        this.W = z2;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.V;
        boolean z = this.W;
        AbstractC7420rb3.c(this.P, this.Q, this.R, this.S, this.T, this.U, interfaceC0035Ai0, z, (C7639sQ) obj, iE, this.Y);
        return UG2.a;
    }
}
