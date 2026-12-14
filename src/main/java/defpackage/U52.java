package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U52 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC3170bi1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U52(String str, InterfaceC0035Ai0 interfaceC0035Ai0, C4264fo0 c4264fo0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, InterfaceC1967Sx1 interfaceC1967Sx1, int i, int i2) {
        super(2);
        this.P = 2;
        this.Q = str;
        this.T = interfaceC0035Ai0;
        this.W = c4264fo0;
        this.U = interfaceC3170bi1;
        this.R = z;
        this.V = z2;
        this.S = interfaceC1967Sx1;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.X | 1);
                boolean z = this.V;
                String str = (String) this.W;
                AbstractC2904ai3.k(this.Q, this.R, (InterfaceC0139Bi0) this.S, (String) this.T, this.U, z, str, (C7639sQ) obj, iE, this.Y);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.X | 1);
                boolean z2 = this.V;
                String str2 = (String) this.W;
                AbstractC2904ai3.k(this.Q, this.R, (InterfaceC0139Bi0) this.S, (String) this.T, this.U, z2, str2, (C7639sQ) obj, iE2, this.Y);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.X | 1);
                boolean z3 = this.V;
                InterfaceC1967Sx1 interfaceC1967Sx1 = (InterfaceC1967Sx1) this.S;
                Bb3.f(this.Q, (InterfaceC0035Ai0) this.T, (C4264fo0) this.W, this.U, this.R, z3, interfaceC1967Sx1, (C7639sQ) obj, iE3, this.Y);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U52(String str, boolean z, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC3170bi1 interfaceC3170bi1, boolean z2, String str3, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = str;
        this.R = z;
        this.S = interfaceC0139Bi0;
        this.T = str2;
        this.U = interfaceC3170bi1;
        this.V = z2;
        this.W = str3;
        this.X = i;
        this.Y = i2;
    }
}
