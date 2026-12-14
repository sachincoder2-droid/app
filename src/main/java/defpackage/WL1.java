package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WL1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WL1(InterfaceC3170bi1 interfaceC3170bi1, long j, float f, long j2, int i, int i2, int i3) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = j;
        this.R = f;
        this.S = j2;
        this.T = i;
        this.U = i2;
        this.V = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        long j = this.S;
        int i = this.T;
        AbstractC3341cM1.a(this.P, this.Q, this.R, j, i, (C7639sQ) obj, iE, this.V);
        return UG2.a;
    }
}
