package defpackage;

/* JADX INFO: renamed from: y91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9180y91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long a0;
    public final /* synthetic */ int b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9180y91(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, long j, boolean z, InterfaceC0035Ai0 interfaceC0035Ai1, String str2, boolean z2, int i, boolean z3, long j2, long j3, int i2, int i3, int i4) {
        super(2);
        this.P = str;
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC0035Ai0;
        this.S = j;
        this.T = z;
        this.U = interfaceC0035Ai1;
        this.V = str2;
        this.W = z2;
        this.X = i;
        this.Y = z3;
        this.Z = j2;
        this.a0 = j3;
        this.b0 = i2;
        this.c0 = i3;
        this.d0 = i4;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iE = Gf3.e(this.b0 | 1);
        int iE2 = Gf3.e(this.c0);
        long j = this.Z;
        long j2 = this.a0;
        AbstractC7529s03.c(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, j, j2, (C7639sQ) obj, iE, iE2, this.d0);
        return UG2.a;
    }
}
