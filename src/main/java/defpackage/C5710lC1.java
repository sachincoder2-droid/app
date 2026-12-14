package defpackage;

/* JADX INFO: renamed from: lC1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5710lC1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ InterfaceC1967Sx1 S;
    public final /* synthetic */ InterfaceC0659Gi0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5710lC1(InterfaceC3170bi1 interfaceC3170bi1, long j, float f, InterfaceC1967Sx1 interfaceC1967Sx1, JN jn, int i, int i2) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = j;
        this.R = f;
        this.S = interfaceC1967Sx1;
        this.T = jn;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        int i = this.V;
        JN jn = (JN) this.T;
        AbstractC4743hb3.a(this.P, this.Q, this.R, this.S, jn, (C7639sQ) obj, iE, i);
        return UG2.a;
    }
}
