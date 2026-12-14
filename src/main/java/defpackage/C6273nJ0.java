package defpackage;

/* JADX INFO: renamed from: nJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6273nJ0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ DJ0 Q;
    public final /* synthetic */ C2442Xm0 R;
    public final /* synthetic */ InterfaceC1967Sx1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C6060mX U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC7451ri W;
    public final /* synthetic */ InterfaceC6916pi X;
    public final /* synthetic */ InterfaceC0139Bi0 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ int a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6273nJ0(InterfaceC3170bi1 interfaceC3170bi1, DJ0 dj0, C2442Xm0 c2442Xm0, InterfaceC1967Sx1 interfaceC1967Sx1, boolean z, C6060mX c6060mX, boolean z2, InterfaceC7451ri interfaceC7451ri, InterfaceC6916pi interfaceC6916pi, InterfaceC0139Bi0 interfaceC0139Bi0, int i, int i2) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = dj0;
        this.R = c2442Xm0;
        this.S = interfaceC1967Sx1;
        this.T = z;
        this.U = c6060mX;
        this.V = z2;
        this.W = interfaceC7451ri;
        this.X = interfaceC6916pi;
        this.Y = interfaceC0139Bi0;
        this.Z = i;
        this.a0 = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Z | 1);
        int iE2 = Gf3.e(this.a0);
        boolean z = this.V;
        InterfaceC7451ri interfaceC7451ri = this.W;
        AbstractC3167bh3.a(this.P, this.Q, this.R, this.S, this.T, this.U, z, interfaceC7451ri, this.X, this.Y, (C7639sQ) obj, iE, iE2);
        return UG2.a;
    }
}
