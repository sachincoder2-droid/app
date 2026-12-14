package defpackage;

/* JADX INFO: renamed from: Eo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0475Eo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0475Eo0(C4804hp0 c4804hp0, long j, boolean z, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.U = c4804hp0;
        this.Q = j;
        this.R = z;
        this.S = interfaceC3170bi1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                long j = this.Q;
                JN jn = (JN) ((InterfaceC0659Gi0) this.U);
                AbstractC7956tb3.m(this.R, j, (InterfaceC3170bi1) this.S, jn, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                boolean z = this.R;
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.S;
                Db3.c((C4804hp0) this.U, this.Q, z, interfaceC3170bi1, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.U;
                long j2 = this.Q;
                AbstractC7203qm1.e(this.R, (InterfaceC0035Ai0) this.S, interfaceC0035Ai0, j2, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0475Eo0(boolean z, long j, InterfaceC3170bi1 interfaceC3170bi1, JN jn, int i) {
        super(2);
        this.R = z;
        this.Q = j;
        this.S = interfaceC3170bi1;
        this.U = jn;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0475Eo0(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, long j, int i) {
        super(2);
        this.R = z;
        this.S = interfaceC0035Ai0;
        this.U = interfaceC0035Ai1;
        this.Q = j;
        this.T = i;
    }
}
