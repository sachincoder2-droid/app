package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class S52 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6986pz0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ long U;
    public final /* synthetic */ InterfaceC0035Ai0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ String X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S52(C6986pz0 c6986pz0, String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, String str2, String str3, long j, boolean z, String str4, int i, int i2) {
        super(2);
        this.P = 2;
        this.Q = c6986pz0;
        this.R = str;
        this.V = interfaceC0035Ai0;
        this.S = interfaceC3170bi1;
        this.T = str2;
        this.X = str3;
        this.U = j;
        this.W = z;
        this.Y = str4;
        this.Z = i;
        this.a0 = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Z | 1);
                int i = this.a0;
                AbstractC2904ai3.j(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (JN) ((InterfaceC0659Gi0) this.Y), c7639sQ, iE, i);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.Z | 1);
                int i2 = this.a0;
                AbstractC2904ai3.j(this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (JN) ((InterfaceC0659Gi0) this.Y), c7639sQ, iE2, i2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.Z | 1);
                AbstractC2904ai3.i(this.Q, this.R, this.V, this.S, this.T, this.X, this.U, this.W, (String) this.Y, c7639sQ, iE3, this.a0);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S52(C6986pz0 c6986pz0, String str, InterfaceC3170bi1 interfaceC3170bi1, String str2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, String str3, JN jn, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = c6986pz0;
        this.R = str;
        this.S = interfaceC3170bi1;
        this.T = str2;
        this.U = j;
        this.V = interfaceC0035Ai0;
        this.W = z;
        this.X = str3;
        this.Y = jn;
        this.Z = i;
        this.a0 = i2;
    }
}
