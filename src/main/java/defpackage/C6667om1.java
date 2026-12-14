package defpackage;

/* JADX INFO: renamed from: om1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6667om1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6667om1(JN jn, InterfaceC3170bi1 interfaceC3170bi1, C5398k30 c5398k30, boolean z, long j, JN jn2, int i) {
        super(2);
        this.U = jn;
        this.Q = interfaceC3170bi1;
        this.W = c5398k30;
        this.R = z;
        this.S = j;
        this.V = jn2;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                JN jn = (JN) ((InterfaceC0555Fi0) this.U);
                JN jn2 = (JN) ((InterfaceC0555Fi0) this.V);
                AbstractC7203qm1.c(jn, this.Q, (C5398k30) this.W, this.R, this.S, jn2, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = this.Q;
                C0117Bc2 c0117Bc2 = (C0117Bc2) this.W;
                ((C0637Gc2) this.U).a((C1703Qj1) this.V, interfaceC3170bi1, c0117Bc2, this.R, this.S, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6667om1(C0637Gc2 c0637Gc2, C1703Qj1 c1703Qj1, InterfaceC3170bi1 interfaceC3170bi1, C0117Bc2 c0117Bc2, boolean z, long j, int i) {
        super(2);
        this.U = c0637Gc2;
        this.V = c1703Qj1;
        this.Q = interfaceC3170bi1;
        this.W = c0117Bc2;
        this.R = z;
        this.S = j;
        this.T = i;
    }
}
