package defpackage;

/* JADX INFO: renamed from: Ar2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0073Ar2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ C1703Qj1 V;
    public final /* synthetic */ InterfaceC0659Gi0 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0073Ar2(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, long j, long j2, C1703Qj1 c1703Qj1, JN jn, int i) {
        super(2);
        this.P = z;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.S = z2;
        this.T = j;
        this.U = j2;
        this.V = c1703Qj1;
        this.W = jn;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        long j = this.U;
        JN jn = (JN) this.W;
        AbstractC0385Dr2.a(this.P, this.Q, this.R, this.S, this.T, j, this.V, jn, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
