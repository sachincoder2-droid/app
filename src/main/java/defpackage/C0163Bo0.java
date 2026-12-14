package defpackage;

/* JADX INFO: renamed from: Bo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0163Bo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ InterfaceC0659Gi0 U;
    public final /* synthetic */ InterfaceC0555Fi0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0163Bo0(String str, String str2, long j, boolean z, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, int i, int i2) {
        super(2);
        this.P = str;
        this.Q = str2;
        this.R = j;
        this.S = z;
        this.T = interfaceC3170bi1;
        this.U = interfaceC0659Gi0;
        this.V = interfaceC0555Fi0;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.U;
        InterfaceC0555Fi0 interfaceC0555Fi0 = this.V;
        AbstractC7956tb3.j(this.P, this.Q, this.R, this.S, this.T, interfaceC0659Gi0, interfaceC0555Fi0, (C7639sQ) obj, iE, this.X);
        return UG2.a;
    }
}
