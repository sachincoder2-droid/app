package defpackage;

/* JADX INFO: renamed from: Zp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2662Zp0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2662Zp0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, C6986pz0 c6986pz0, boolean z2, boolean z3, int i, int i2) {
        super(2);
        this.P = 3;
        this.Q = str;
        this.R = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.U = z;
        this.S = c6986pz0;
        this.V = z2;
        this.W = z3;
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
                boolean z2 = this.W;
                AbstractC5016ic3.b(this.Q, (UU1) this.R, (ZA2) this.S, this.T, this.U, z, z2, (C7639sQ) obj, iE, this.Y);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.X | 1);
                boolean z3 = this.V;
                boolean z4 = this.W;
                AbstractC5016ic3.b(this.Q, (UU1) this.R, (ZA2) this.S, this.T, this.U, z3, z4, (C7639sQ) obj, iE2, this.Y);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.X | 1);
                boolean z5 = this.V;
                boolean z6 = this.W;
                AbstractC5016ic3.b(this.Q, (UU1) this.R, (ZA2) this.S, this.T, this.U, z5, z6, (C7639sQ) obj, iE3, this.Y);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.X | 1);
                boolean z7 = this.V;
                boolean z8 = this.W;
                IH.a(this.Q, (InterfaceC0035Ai0) this.R, this.T, this.U, (C6986pz0) this.S, z7, z8, (C7639sQ) obj, iE4, this.Y);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2662Zp0(String str, UU1 uu1, ZA2 za2, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, boolean z3, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = str;
        this.R = uu1;
        this.S = za2;
        this.T = interfaceC3170bi1;
        this.U = z;
        this.V = z2;
        this.W = z3;
        this.X = i;
        this.Y = i2;
    }
}
