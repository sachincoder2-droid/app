package defpackage;

/* JADX INFO: renamed from: e5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3801e5 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C3724dn T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3801e5(String str, String str2, boolean z, boolean z2, C3724dn c3724dn, String str3, boolean z3, C3266c5 c3266c5, int i) {
        super(2);
        this.P = str;
        this.Q = str2;
        this.R = z;
        this.S = z2;
        this.T = c3724dn;
        this.U = str3;
        this.V = z3;
        this.W = c3266c5;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        String str = this.U;
        C3266c5 c3266c5 = (C3266c5) this.W;
        L83.p(this.P, this.Q, this.R, this.S, this.T, str, this.V, c3266c5, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
