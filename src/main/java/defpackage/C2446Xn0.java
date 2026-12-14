package defpackage;

/* JADX INFO: renamed from: Xn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2446Xn0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2446Xn0(int i, InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, int i2) {
        super(2);
        this.Q = i;
        this.R = interfaceC3170bi1;
        this.S = j;
        this.T = j2;
        this.V = interfaceC0659Gi0;
        this.W = interfaceC0555Fi0;
        this.X = jn;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Q | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = this.R;
                EnumC8689wK1 enumC8689wK1 = (EnumC8689wK1) this.X;
                AbstractC6349nb3.a((String) this.V, this.S, this.T, (EnumC2550Yn0) this.W, interfaceC3170bi1, enumC8689wK1, (C7639sQ) obj, iE, this.U);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.V;
                JN jn = (JN) ((InterfaceC0555Fi0) this.X);
                AbstractC1632Pr2.c(this.Q, this.R, this.S, this.T, interfaceC0659Gi0, (InterfaceC0555Fi0) this.W, jn, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2446Xn0(String str, long j, long j2, EnumC2550Yn0 enumC2550Yn0, InterfaceC3170bi1 interfaceC3170bi1, EnumC8689wK1 enumC8689wK1, int i, int i2) {
        super(2);
        this.V = str;
        this.S = j;
        this.T = j2;
        this.W = enumC2550Yn0;
        this.R = interfaceC3170bi1;
        this.X = enumC8689wK1;
        this.Q = i;
        this.U = i2;
    }
}
