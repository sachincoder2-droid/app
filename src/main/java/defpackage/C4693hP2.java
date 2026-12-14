package defpackage;

/* JADX INFO: renamed from: hP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4693hP2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ YO2 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ long S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4693hP2(YO2 yo2, boolean z, boolean z2, long j, boolean z3, C1591Ph1 c1591Ph1, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.P = yo2;
        this.Q = z;
        this.R = z2;
        this.S = j;
        this.T = z3;
        this.U = c1591Ph1;
        this.V = interfaceC0035Ai0;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        boolean z = this.T;
        C1591Ph1 c1591Ph1 = (C1591Ph1) this.U;
        Ff3.e(this.P, this.Q, this.R, this.S, z, c1591Ph1, this.V, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
