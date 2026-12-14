package defpackage;

/* JADX INFO: renamed from: lo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5870lo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6986pz0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC3170bi1 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5870lo0(C6986pz0 c6986pz0, String str, long j, float f, float f2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, long j2, int i, int i2) {
        super(2);
        this.P = c6986pz0;
        this.Q = str;
        this.R = j;
        this.S = f;
        this.T = f2;
        this.U = interfaceC0035Ai0;
        this.V = interfaceC3170bi1;
        this.W = j2;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.X | 1);
        InterfaceC3170bi1 interfaceC3170bi1 = this.V;
        long j = this.W;
        AbstractC7420rb3.d(this.P, this.Q, this.R, this.S, this.T, this.U, interfaceC3170bi1, j, (C7639sQ) obj, iE, this.Y);
        return UG2.a;
    }
}
