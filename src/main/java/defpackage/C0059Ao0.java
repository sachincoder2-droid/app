package defpackage;

/* JADX INFO: renamed from: Ao0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0059Ao0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C6986pz0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ C4264fo0 U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0059Ao0(C6986pz0 c6986pz0, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C4264fo0 c4264fo0, long j, int i, int i2) {
        super(2);
        this.P = c6986pz0;
        this.Q = str;
        this.R = str2;
        this.S = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.U = c4264fo0;
        this.V = j;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        C4264fo0 c4264fo0 = this.U;
        long j = this.V;
        AbstractC7956tb3.i(this.P, this.Q, this.R, this.S, this.T, c4264fo0, j, (C7639sQ) obj, iE, this.X);
        return UG2.a;
    }
}
