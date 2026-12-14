package defpackage;

/* JADX INFO: renamed from: bM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3074bM1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ float T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3074bM1(InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, int i, float f, int i2) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = j;
        this.R = j2;
        this.S = i;
        this.T = f;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        long j = this.Q;
        long j2 = this.R;
        AbstractC3341cM1.c(this.P, j, j2, this.S, this.T, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
