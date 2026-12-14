package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VD extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC0347Di0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VD(String str, C6986pz0 c6986pz0, boolean z, boolean z2, long j, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.Q = str;
        this.W = c6986pz0;
        this.R = z;
        this.S = z2;
        this.T = j;
        this.X = interfaceC0035Ai0;
        this.U = i;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                boolean z = this.S;
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.X;
                Sg3.b(this.R, this.Q, this.T, (String) this.W, z, interfaceC0659Gi0, (C7639sQ) obj, iE, this.V);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                long j = this.T;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.X;
                AbstractC8331v01.c(this.Q, (C6986pz0) this.W, this.R, this.S, j, interfaceC0035Ai0, (C7639sQ) obj, iE2, this.V);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VD(boolean z, String str, long j, String str2, boolean z2, InterfaceC0659Gi0 interfaceC0659Gi0, int i, int i2) {
        super(2);
        this.R = z;
        this.Q = str;
        this.T = j;
        this.W = str2;
        this.S = z2;
        this.X = interfaceC0659Gi0;
        this.U = i;
        this.V = i2;
    }
}
