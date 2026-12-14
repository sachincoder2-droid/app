package defpackage;

/* JADX INFO: renamed from: yr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9367yr2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0555Fi0 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ C1703Qj1 X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9367yr2(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, long j, long j2, C1703Qj1 c1703Qj1, int i) {
        super(2);
        this.P = z;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.S = z2;
        this.T = interfaceC0555Fi0;
        this.U = interfaceC0555Fi1;
        this.V = j;
        this.W = j2;
        this.X = c1703Qj1;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.U;
        long j = this.V;
        AbstractC0385Dr2.b(this.P, this.Q, this.R, this.S, this.T, interfaceC0555Fi0, j, this.W, this.X, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
