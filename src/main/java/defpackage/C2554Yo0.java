package defpackage;

/* JADX INFO: renamed from: Yo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2554Yo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ ZA2 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2554Yo0(String str, ZA2 za2, long j, InterfaceC3170bi1 interfaceC3170bi1, int i, long j2, int i2, int i3) {
        super(2);
        this.P = str;
        this.Q = za2;
        this.R = j;
        this.S = interfaceC3170bi1;
        this.T = i;
        this.U = j2;
        this.V = i2;
        this.W = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.V | 1);
        int i = this.T;
        long j = this.U;
        Bb3.b(this.P, this.Q, this.R, this.S, i, j, (C7639sQ) obj, iE, this.W);
        return UG2.a;
    }
}
