package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R52 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6986pz0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ String V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R52(C6986pz0 c6986pz0, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, long j, String str3, int i) {
        super(2);
        this.P = c6986pz0;
        this.Q = str;
        this.R = str2;
        this.S = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.U = j;
        this.V = str3;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.S;
        InterfaceC3170bi1 interfaceC3170bi1 = this.T;
        AbstractC2904ai3.h(this.P, this.Q, this.R, interfaceC0035Ai0, interfaceC3170bi1, this.U, this.V, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
