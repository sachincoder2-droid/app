package defpackage;

/* JADX INFO: renamed from: ho0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4800ho0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ EnumC8689wK1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ InterfaceC3170bi1 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ long X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4800ho0(String str, String str2, EnumC8689wK1 enumC8689wK1, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0035Ai0 interfaceC0035Ai2, long j, int i) {
        super(2);
        this.P = str;
        this.Q = str2;
        this.R = enumC8689wK1;
        this.S = str3;
        this.T = interfaceC0035Ai0;
        this.U = interfaceC0035Ai1;
        this.V = interfaceC3170bi1;
        this.W = interfaceC0035Ai2;
        this.X = j;
        this.Y = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.U;
        InterfaceC3170bi1 interfaceC3170bi1 = this.V;
        AbstractC7420rb3.b(this.P, this.Q, this.R, this.S, this.T, interfaceC0035Ai0, interfaceC3170bi1, this.W, this.X, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
