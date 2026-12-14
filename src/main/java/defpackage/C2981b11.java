package defpackage;

/* JADX INFO: renamed from: b11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2981b11 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC3170bi1 S;
    public final /* synthetic */ C6986pz0 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2981b11(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, C6986pz0 c6986pz0, boolean z, long j, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = str;
        this.R = interfaceC0035Ai0;
        this.S = interfaceC3170bi1;
        this.T = c6986pz0;
        this.U = z;
        this.V = j;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.W | 1);
                boolean z = this.U;
                long j = this.V;
                AbstractC3248c11.a(this.Q, this.R, this.S, this.T, z, j, (C7639sQ) obj, iE, this.X);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                boolean z2 = this.U;
                long j2 = this.V;
                AbstractC3248c11.a(this.Q, this.R, this.S, this.T, z2, j2, (C7639sQ) obj, iE2, this.X);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.W | 1);
                boolean z3 = this.U;
                long j3 = this.V;
                AbstractC3248c11.c(this.Q, this.R, this.S, this.T, z3, j3, (C7639sQ) obj, iE3, this.X);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.W | 1);
                boolean z4 = this.U;
                long j4 = this.V;
                AbstractC3248c11.c(this.Q, this.R, this.S, this.T, z4, j4, (C7639sQ) obj, iE4, this.X);
                break;
        }
        return UG2.a;
    }
}
