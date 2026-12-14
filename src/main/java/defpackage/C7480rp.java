package defpackage;

/* JADX INFO: renamed from: rp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7480rp extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ ZA2 R;
    public final /* synthetic */ InterfaceC0139Bi0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ InterfaceC9499zM X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7480rp(String str, InterfaceC3170bi1 interfaceC3170bi1, ZA2 za2, InterfaceC0139Bi0 interfaceC0139Bi0, int i, boolean z, int i2, int i3, InterfaceC9499zM interfaceC9499zM, int i4, int i5) {
        super(2);
        this.P = str;
        this.Q = interfaceC3170bi1;
        this.R = za2;
        this.S = interfaceC0139Bi0;
        this.T = i;
        this.U = z;
        this.V = i2;
        this.W = i3;
        this.X = interfaceC9499zM;
        this.Y = i4;
        this.Z = i5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.Y | 1);
        int i = this.W;
        InterfaceC9499zM interfaceC9499zM = this.X;
        Cc3.b(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, i, interfaceC9499zM, (C7639sQ) obj, iE, this.Z);
        return UG2.a;
    }
}
