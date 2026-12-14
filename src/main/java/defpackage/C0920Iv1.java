package defpackage;

/* JADX INFO: renamed from: Iv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0920Iv1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0347Di0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920Iv1(InterfaceC3170bi1 interfaceC3170bi1, long j, long j2, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC0555Fi0 interfaceC0555Fi0, JN jn, int i) {
        super(2);
        this.T = interfaceC3170bi1;
        this.Q = j;
        this.R = j2;
        this.U = interfaceC0659Gi0;
        this.V = interfaceC0555Fi0;
        this.W = jn;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                long j = this.R;
                G3 g3 = (G3) ((InterfaceC0139Bi0) this.W);
                AbstractC1128Kv1.e((EnumC0400Dv1) this.T, (EnumC1543Ov1) this.U, this.Q, j, (C3752du0) this.V, g3, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.S | 1);
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.U;
                JN jn = (JN) ((InterfaceC0555Fi0) this.W);
                AbstractC1632Pr2.d((InterfaceC3170bi1) this.T, this.Q, this.R, interfaceC0659Gi0, (InterfaceC0555Fi0) this.V, jn, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0920Iv1(EnumC0400Dv1 enumC0400Dv1, EnumC1543Ov1 enumC1543Ov1, long j, long j2, C3752du0 c3752du0, G3 g3, int i) {
        super(2);
        this.T = enumC0400Dv1;
        this.U = enumC1543Ov1;
        this.Q = j;
        this.R = j2;
        this.V = c3752du0;
        this.W = g3;
        this.S = i;
    }
}
