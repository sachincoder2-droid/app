package defpackage;

/* JADX INFO: renamed from: km1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5595km1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ InterfaceC3170bi1 Q;
    public final /* synthetic */ E92 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ float U;
    public final /* synthetic */ UU2 V;
    public final /* synthetic */ InterfaceC0659Gi0 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5595km1(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, long j2, float f, UU2 uu2, JN jn, int i) {
        super(2);
        this.Q = interfaceC3170bi1;
        this.R = e92;
        this.S = j;
        this.T = j2;
        this.U = f;
        this.V = uu2;
        this.W = jn;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.X | 1);
                long j = this.T;
                JN jn = (JN) this.W;
                UU2 uu2 = this.V;
                InterfaceC3170bi1 interfaceC3170bi1 = this.Q;
                E92 e92 = this.R;
                long j2 = this.S;
                AbstractC7203qm1.a(this.U, iE, j2, j, jn, (C7639sQ) obj, interfaceC3170bi1, e92, uu2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.X | 1);
                float f = this.U;
                JN jn2 = (JN) this.W;
                AbstractC7203qm1.b(f, iE2, this.S, this.T, jn2, (C7639sQ) obj, this.Q, this.R, this.V);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5595km1(UU2 uu2, InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, long j2, float f, JN jn, int i) {
        super(2);
        this.V = uu2;
        this.Q = interfaceC3170bi1;
        this.R = e92;
        this.S = j;
        this.T = j2;
        this.U = f;
        this.W = jn;
        this.X = i;
    }
}
