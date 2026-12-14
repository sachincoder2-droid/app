package defpackage;

/* JADX INFO: renamed from: Ax0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0095Ax0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ AbstractC5375jy1 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ X8 S;
    public final /* synthetic */ InterfaceC6312nT T;
    public final /* synthetic */ float U;
    public final /* synthetic */ C0482Eq V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0095Ax0(AbstractC5375jy1 abstractC5375jy1, String str, InterfaceC3170bi1 interfaceC3170bi1, X8 x8, InterfaceC6312nT interfaceC6312nT, float f, C0482Eq c0482Eq, int i, int i2) {
        super(2);
        this.P = abstractC5375jy1;
        this.Q = str;
        this.R = interfaceC3170bi1;
        this.S = x8;
        this.T = interfaceC6312nT;
        this.U = f;
        this.V = c0482Eq;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        float f = this.U;
        C0482Eq c0482Eq = this.V;
        AbstractC5030if3.a(this.P, this.Q, this.R, this.S, this.T, f, c0482Eq, (C7639sQ) obj, iE, this.X);
        return UG2.a;
    }
}
