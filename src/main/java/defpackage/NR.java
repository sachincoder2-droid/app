package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NR extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C8715wR P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C4698hR R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NR(C8715wR c8715wR, boolean z, C4698hR c4698hR, String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0, D1 d1, CR cr, C3430ch c3430ch, FR fr, int i) {
        super(2);
        this.P = c8715wR;
        this.Q = z;
        this.R = c4698hR;
        this.S = str;
        this.T = str2;
        this.U = interfaceC0139Bi0;
        this.V = d1;
        this.W = cr;
        this.X = c3430ch;
        this.Y = fr;
        this.Z = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Z | 1);
        D1 d1 = (D1) this.V;
        CR cr = (CR) this.W;
        C3430ch c3430ch = (C3430ch) this.X;
        FR fr = (FR) this.Y;
        AbstractC5312ji3.q(this.P, this.Q, this.R, this.S, this.T, this.U, d1, cr, c3430ch, fr, (C7639sQ) obj, iE);
        return UG2.a;
    }
}
