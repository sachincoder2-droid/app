package defpackage;

/* JADX INFO: renamed from: jK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5204jK extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC0347Di0 X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5204jK(C3064bK c3064bK, int i, boolean z, D1 d1, C3866eK c3866eK, C2397Xb c2397Xb, C6727p1 c6727p1, C3866eK c3866eK2, int i2) {
        super(2);
        this.V = c3064bK;
        this.T = i;
        this.S = z;
        this.Q = d1;
        this.R = c3866eK;
        this.W = c2397Xb;
        this.X = c6727p1;
        this.Y = c3866eK2;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.U | 1);
                Jh3.e((C3064bK) this.V, this.T, this.S, (D1) this.Q, (C3866eK) this.R, (C2397Xb) ((InterfaceC0035Ai0) this.W), (C6727p1) ((InterfaceC0035Ai0) this.X), (C3866eK) ((InterfaceC0035Ai0) this.Y), c7639sQ, iE);
                break;
            default:
                int iE2 = Gf3.e(this.T | 1);
                AbstractC9564zb3.b((String) this.V, this.Q, (String) this.W, (InterfaceC0555Fi0) this.X, (String) this.Y, this.R, this.S, c7639sQ, iE2, this.U);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5204jK(String str, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, InterfaceC0555Fi0 interfaceC0555Fi0, String str3, InterfaceC0035Ai0 interfaceC0035Ai1, boolean z, int i, int i2) {
        super(2);
        this.V = str;
        this.Q = interfaceC0035Ai0;
        this.W = str2;
        this.X = interfaceC0555Fi0;
        this.Y = str3;
        this.R = interfaceC0035Ai1;
        this.S = z;
        this.T = i;
        this.U = i2;
    }
}
