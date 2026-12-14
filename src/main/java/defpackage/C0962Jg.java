package defpackage;

/* JADX INFO: renamed from: Jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0962Jg extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ String Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0962Jg(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC3170bi1 interfaceC3170bi1, String str, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, int i, int i2) {
        super(2);
        this.W = interfaceC0139Bi0;
        this.S = interfaceC3170bi1;
        this.Q = str;
        this.R = interfaceC0035Ai0;
        this.T = z;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.R;
                boolean z = this.T;
                AbstractC3137bb3.a((InterfaceC0139Bi0) this.W, this.S, this.Q, interfaceC0035Ai0, z, (C7639sQ) obj, iE, this.V);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                C6986pz0 c6986pz0 = (C6986pz0) this.W;
                boolean z2 = this.T;
                AbstractC7956tb3.q(this.Q, (InterfaceC0035Ai0) this.R, this.S, c6986pz0, z2, (C7639sQ) obj, iE2, this.V);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.U | 1);
                boolean z3 = this.T;
                AbstractC9264yU0.e(this.Q, (InterfaceC0139Bi0) this.W, (String) this.R, this.S, z3, (C7639sQ) obj, iE3, this.V);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0962Jg(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, boolean z, int i, int i2) {
        super(2);
        this.Q = str;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC3170bi1;
        this.W = c6986pz0;
        this.T = z;
        this.U = i;
        this.V = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0962Jg(String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, int i, int i2) {
        super(2);
        this.Q = str;
        this.W = interfaceC0139Bi0;
        this.R = str2;
        this.S = interfaceC3170bi1;
        this.T = z;
        this.U = i;
        this.V = i2;
    }
}
