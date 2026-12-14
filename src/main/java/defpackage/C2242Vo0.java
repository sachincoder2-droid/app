package defpackage;

/* JADX INFO: renamed from: Vo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2242Vo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2242Vo0(String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC3170bi1 interfaceC3170bi1, String str3, int i, InterfaceC0035Ai0 interfaceC0035Ai0, int i2, int i3) {
        super(2);
        this.P = str;
        this.Q = interfaceC0139Bi0;
        this.R = str2;
        this.S = interfaceC3170bi1;
        this.T = str3;
        this.U = i;
        this.V = interfaceC0035Ai0;
        this.W = i2;
        this.X = i3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.W | 1);
        int i = this.U;
        InterfaceC0035Ai0 interfaceC0035Ai0 = this.V;
        AbstractC9564zb3.c(this.P, this.Q, this.R, this.S, this.T, i, interfaceC0035Ai0, (C7639sQ) obj, iE, this.X);
        return UG2.a;
    }
}
