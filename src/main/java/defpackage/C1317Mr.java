package defpackage;

/* JADX INFO: renamed from: Mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1317Mr extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC0347Di0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317Mr(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, boolean z, KH kh, InterfaceC0659Gi0 interfaceC0659Gi0, int i) {
        super(2);
        this.Q = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.R = z;
        this.U = kh;
        this.V = interfaceC0659Gi0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.S | 1);
                String str = (String) this.U;
                C7599sG c7599sG = (C7599sG) ((InterfaceC0555Fi0) this.V);
                AbstractC1629Pr.c((C5286jd2) this.T, this.R, str, (InterfaceC0035Ai0) this.Q, c7599sG, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.S | 1);
                KH kh = (KH) this.U;
                InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.V;
                IH.b((InterfaceC0035Ai0) this.Q, (InterfaceC3170bi1) this.T, this.R, kh, interfaceC0659Gi0, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.S | 1);
                boolean z = this.R;
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.T;
                AbstractC9564zb3.a((String) this.U, z, interfaceC3170bi1, (String) this.V, (InterfaceC0035Ai0) this.Q, (C7639sQ) obj, iE3);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.S | 1);
                boolean z2 = this.R;
                C1833Rq c1833Rq = (C1833Rq) ((InterfaceC0035Ai0) this.Q);
                AbstractC6230n83.b((C1396Nk2) this.T, (S72) this.U, z2, c1833Rq, (InterfaceC0035Ai0) this.V, (C7639sQ) obj, iE4);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iE5 = Gf3.e(this.S | 1);
                K32 k32 = (K32) ((InterfaceC0139Bi0) this.U);
                C5891lt1 c5891lt1 = (C5891lt1) ((InterfaceC0139Bi0) this.Q);
                K32 k33 = (K32) ((InterfaceC0139Bi0) this.V);
                S32.a(this.R, (InterfaceC6289nN0) this.T, k32, c5891lt1, k33, (C7639sQ) obj, iE5);
                break;
            default:
                ((Number) obj2).intValue();
                int iE6 = Gf3.e(this.S | 1);
                boolean z3 = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.Q;
                AbstractC4510gi3.e((String) this.U, (InterfaceC0139Bi0) this.T, (String) this.V, z3, interfaceC0035Ai0, (C7639sQ) obj, iE6);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317Mr(C5286jd2 c5286jd2, boolean z, String str, InterfaceC0035Ai0 interfaceC0035Ai0, C7599sG c7599sG, int i) {
        super(2);
        this.T = c5286jd2;
        this.R = z;
        this.U = str;
        this.Q = interfaceC0035Ai0;
        this.V = c7599sG;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317Mr(C1396Nk2 c1396Nk2, S72 s72, boolean z, C1833Rq c1833Rq, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.T = c1396Nk2;
        this.U = s72;
        this.R = z;
        this.Q = c1833Rq;
        this.V = interfaceC0035Ai0;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317Mr(String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.U = str;
        this.T = interfaceC0139Bi0;
        this.V = str2;
        this.R = z;
        this.Q = interfaceC0035Ai0;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317Mr(String str, boolean z, InterfaceC3170bi1 interfaceC3170bi1, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.U = str;
        this.R = z;
        this.T = interfaceC3170bi1;
        this.V = str2;
        this.Q = interfaceC0035Ai0;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1317Mr(boolean z, InterfaceC6289nN0 interfaceC6289nN0, K32 k32, C5891lt1 c5891lt1, K32 k33, int i) {
        super(2);
        this.R = z;
        this.T = interfaceC6289nN0;
        this.U = k32;
        this.Q = c5891lt1;
        this.V = k33;
        this.S = i;
    }
}
