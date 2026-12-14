package defpackage;

/* JADX INFO: renamed from: kE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5448kE extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5448kE(C3952ee1 c3952ee1, long j, String str, C2397Xb c2397Xb, int i) {
        super(2);
        this.P = 3;
        this.S = c3952ee1;
        this.Q = j;
        this.U = str;
        this.T = c2397Xb;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                C1833Rq c1833Rq = (C1833Rq) ((InterfaceC0035Ai0) this.T);
                C1833Rq c1833Rq2 = (C1833Rq) ((InterfaceC0035Ai0) this.U);
                Tg3.c((C5706lB1) this.S, this.Q, c1833Rq, c1833Rq2, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC1618Po0.i((String) this.S, (String) this.T, this.Q, (InterfaceC3170bi1) this.U, (C7639sQ) obj, Gf3.e(this.R | 1));
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                String str = (String) this.T;
                AbstractC3760dw0.b((C3334cK2) ((AbstractC5375jy1) this.S), str, (InterfaceC3170bi1) this.U, this.Q, (C7639sQ) obj, iE2);
                break;
            case 3:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.R | 1);
                long j = this.Q;
                C2397Xb c2397Xb = (C2397Xb) ((InterfaceC0035Ai0) this.T);
                AbstractC7534s13.b((C3952ee1) this.S, j, (String) this.U, c2397Xb, (C7639sQ) obj, iE3);
                break;
            case 4:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.R | 1);
                C2397Xb c2397Xb2 = (C2397Xb) ((InterfaceC0035Ai0) this.T);
                TW0 tw0 = (TW0) ((InterfaceC0035Ai0) this.U);
                Xa3.a((C9185yA1) this.S, this.Q, c2397Xb2, tw0, (C7639sQ) obj, iE4);
                break;
            default:
                ((Number) obj2).intValue();
                int iE5 = Gf3.e(this.R | 1);
                C7038q92 c7038q92 = (C7038q92) ((InterfaceC0035Ai0) this.T);
                C1591Ph1 c1591Ph1 = (C1591Ph1) ((InterfaceC0035Ai0) this.U);
                Qg3.c((C2837aU0) this.S, this.Q, c7038q92, c1591Ph1, (C7639sQ) obj, iE5);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5448kE(C3334cK2 c3334cK2, String str, InterfaceC3170bi1 interfaceC3170bi1, long j, int i) {
        super(2);
        this.P = 2;
        this.S = c3334cK2;
        this.T = str;
        this.U = interfaceC3170bi1;
        this.Q = j;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5448kE(Object obj, long j, HH0 hh0, HH0 hh1, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.Q = j;
        this.T = hh0;
        this.U = hh1;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5448kE(String str, String str2, long j, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.P = 1;
        this.S = str;
        this.T = str2;
        this.Q = j;
        this.U = interfaceC3170bi1;
        this.R = i;
    }
}
