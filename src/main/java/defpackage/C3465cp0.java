package defpackage;

/* JADX INFO: renamed from: cp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3465cp0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ InterfaceC1967Sx1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ InterfaceC0347Di0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3465cp0(InterfaceC0035Ai0 interfaceC0035Ai0, C4264fo0 c4264fo0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, Boolean bool, String str, InterfaceC1967Sx1 interfaceC1967Sx1, JN jn, int i, int i2) {
        super(2);
        this.P = 0;
        this.W = interfaceC0035Ai0;
        this.X = c4264fo0;
        this.Q = interfaceC3170bi1;
        this.S = z;
        this.T = z2;
        this.Y = bool;
        this.Z = str;
        this.R = interfaceC1967Sx1;
        this.a0 = jn;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                int i = this.V;
                JN jn = (JN) ((InterfaceC0659Gi0) this.a0);
                Bb3.e((InterfaceC0035Ai0) this.W, (C4264fo0) this.X, this.Q, this.S, this.T, (Boolean) this.Y, (String) this.Z, this.R, jn, (C7639sQ) obj, iE, i);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                boolean z = this.T;
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.a0;
                Zg3.a(this.Q, (C9224yK0) this.W, this.R, this.S, (InterfaceC7451ri) this.X, (W8) this.Y, (C6060mX) this.Z, z, interfaceC0139Bi0, (C7639sQ) obj, iE2, this.V);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.U | 1);
                boolean z2 = this.T;
                InterfaceC0139Bi0 interfaceC0139Bi1 = (InterfaceC0139Bi0) this.a0;
                Zg3.b(this.Q, (C9224yK0) this.W, this.R, this.S, (InterfaceC6916pi) this.X, (C1309Mp) this.Y, (C6060mX) this.Z, z2, interfaceC0139Bi1, (C7639sQ) obj, iE3, this.V);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3465cp0(InterfaceC3170bi1 interfaceC3170bi1, C9224yK0 c9224yK0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, Object obj, Object obj2, C6060mX c6060mX, boolean z2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = interfaceC3170bi1;
        this.W = c9224yK0;
        this.R = interfaceC1967Sx1;
        this.S = z;
        this.X = obj;
        this.Y = obj2;
        this.Z = c6060mX;
        this.T = z2;
        this.a0 = interfaceC0139Bi0;
        this.U = i;
        this.V = i2;
    }
}
