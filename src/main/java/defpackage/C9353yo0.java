package defpackage;

/* JADX INFO: renamed from: yo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9353yo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9353yo0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, C6986pz0 c6986pz0, int i, int i2) {
        super(2);
        this.P = 2;
        this.Q = str;
        this.U = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = z2;
        this.V = c6986pz0;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.W | 1);
                ZA2 za2 = (ZA2) this.U;
                C8427vM c8427vM = (C8427vM) this.V;
                AbstractC7956tb3.h(this.Q, this.R, this.S, this.T, za2, c8427vM, (C7639sQ) obj, iE, this.X);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.W | 1);
                ZA2 za3 = (ZA2) this.U;
                C8427vM c8427vM2 = (C8427vM) this.V;
                AbstractC7956tb3.h(this.Q, this.R, this.S, this.T, za3, c8427vM2, (C7639sQ) obj, iE2, this.X);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.W | 1);
                boolean z = this.T;
                C6986pz0 c6986pz0 = (C6986pz0) this.V;
                AbstractC4624h83.a(this.Q, (InterfaceC0035Ai0) this.U, this.R, this.S, z, c6986pz0, (C7639sQ) obj, iE3, this.X);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9353yo0(String str, InterfaceC3170bi1 interfaceC3170bi1, boolean z, boolean z2, ZA2 za2, C8427vM c8427vM, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = str;
        this.R = interfaceC3170bi1;
        this.S = z;
        this.T = z2;
        this.U = za2;
        this.V = c8427vM;
        this.W = i;
        this.X = i2;
    }
}
