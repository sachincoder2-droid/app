package defpackage;

/* JADX INFO: renamed from: Ub0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2086Ub0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6986pz0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2086Ub0(C6986pz0 c6986pz0, String str, long j, int i, int i2) {
        super(2);
        this.P = c6986pz0;
        this.Q = str;
        this.R = j;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.S | 1);
        String str = this.Q;
        long j = this.R;
        AbstractC2190Vb0.f(this.P, str, j, (C7639sQ) obj, iE, this.T);
        return UG2.a;
    }
}
