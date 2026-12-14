package defpackage;

/* JADX INFO: renamed from: Fb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0526Fb extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0526Fb(JN jn, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, boolean z, C4493gf1 c4493gf1, InterfaceC1967Sx1 interfaceC1967Sx1, C1703Qj1 c1703Qj1, int i, int i2) {
        super(2);
        this.U = jn;
        this.R = interfaceC0035Ai0;
        this.X = interfaceC3170bi1;
        this.V = interfaceC0555Fi0;
        this.W = interfaceC0555Fi1;
        this.Q = z;
        this.Y = c4493gf1;
        this.Z = interfaceC1967Sx1;
        this.a0 = c1703Qj1;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC0630Gb.b((JN) ((InterfaceC0555Fi0) this.U), this.R, (InterfaceC3170bi1) this.X, (InterfaceC0555Fi0) this.V, (InterfaceC0555Fi0) this.W, this.Q, (C4493gf1) this.Y, (InterfaceC1967Sx1) this.Z, (C1703Qj1) this.a0, (C7639sQ) obj, Gf3.e(this.S | 1), this.T);
                break;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.a0;
                Za3.b((String) this.U, (String) this.V, this.Q, (String) this.W, this.R, (String) this.X, (String) this.Y, (String) this.Z, interfaceC0035Ai0, (C7639sQ) obj, iE, this.T);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0526Fb(String str, String str2, boolean z, String str3, InterfaceC0035Ai0 interfaceC0035Ai0, String str4, String str5, String str6, InterfaceC0035Ai0 interfaceC0035Ai1, int i, int i2) {
        super(2);
        this.U = str;
        this.V = str2;
        this.Q = z;
        this.W = str3;
        this.R = interfaceC0035Ai0;
        this.X = str4;
        this.Y = str5;
        this.Z = str6;
        this.a0 = interfaceC0035Ai1;
        this.S = i;
        this.T = i2;
    }
}
