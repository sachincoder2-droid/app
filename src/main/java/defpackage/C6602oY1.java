package defpackage;

/* JADX INFO: renamed from: oY1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6602oY1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6602oY1(String str, String str2, long j, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = str;
        this.Q = str2;
        this.R = j;
        this.S = z;
        this.T = interfaceC0035Ai0;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.U | 1);
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.T;
        AbstractC5307jh3.d(this.P, this.Q, this.R, this.S, interfaceC0035Ai0, (C7639sQ) obj, iE, this.V);
        return UG2.a;
    }
}
