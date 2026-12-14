package defpackage;

/* JADX INFO: renamed from: sr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7756sr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8024tr P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ float S;
    public final /* synthetic */ E92 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7756sr(C8024tr c8024tr, InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, E92 e92, long j, int i, int i2) {
        super(2);
        this.P = c8024tr;
        this.Q = interfaceC3170bi1;
        this.R = f;
        this.S = f2;
        this.T = e92;
        this.U = j;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        E92 e92 = this.T;
        long j = this.U;
        this.P.a(this.Q, this.R, this.S, e92, j, (C7639sQ) obj, iE, this.W);
        return UG2.a;
    }
}
