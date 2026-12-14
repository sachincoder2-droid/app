package defpackage;

/* JADX INFO: renamed from: gI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4397gI2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C4665hI2 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4397gI2(C4665hI2 c4665hI2, long j, InterfaceC3170bi1 interfaceC3170bi1, boolean z, int i, int i2) {
        super(2);
        this.P = c4665hI2;
        this.Q = j;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.T | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.R;
        boolean z = this.S;
        Ue3.a(this.P, this.Q, interfaceC3170bi1, z, (C7639sQ) obj, iE, this.U);
        return UG2.a;
    }
}
