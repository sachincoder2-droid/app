package defpackage;

/* JADX INFO: renamed from: Nk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1395Nk1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1395Nk1(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.P = i2;
        this.S = obj;
        this.Q = obj2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC2331Wk1.d((AbstractC6978px0) this.S, (InterfaceC0035Ai0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 1:
                int iE = Gf3.e(this.R | 1);
                AbstractC9172y73.b((C8282uo1) this.S, (C5806la1) ((InterfaceC0035Ai0) this.Q), c7639sQ, iE);
                break;
            case 2:
                AbstractC8373v83.b((C5359ju1) this.S, (InterfaceC0035Ai0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 3:
                AbstractC8373v83.d((C5895lu1) this.S, (InterfaceC0139Bi0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 4:
                int iE2 = Gf3.e(this.R | 1);
                AbstractC1128Kv1.f((EnumC1543Ov1) this.S, (G3) ((InterfaceC0139Bi0) this.Q), c7639sQ, iE2);
                break;
            case 5:
                Za3.d((C1033Jx2) this.S, (InterfaceC0035Ai0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 6:
                AbstractC5174jC1.a((EnumC6382ni1) this.S, (InterfaceC3170bi1) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 7:
                int iE3 = Gf3.e(this.R | 1);
                AbstractC5693l82.e((String) this.S, (JN) ((InterfaceC0555Fi0) this.Q), c7639sQ, iE3);
                break;
            case 8:
                D03.c((C4494gf2) this.S, (C4499gg2) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 9:
                int iE4 = Gf3.e(this.R | 1);
                D03.d((C4494gf2) this.S, (TZ0) ((InterfaceC0035Ai0) this.Q), c7639sQ, iE4);
                break;
            case 10:
                AbstractC3538d53.c((C1396Nk2) this.S, (InterfaceC3170bi1) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case 11:
                int iE5 = Gf3.e(this.R | 1);
                AbstractC0385Dr2.d((JN) ((InterfaceC0555Fi0) this.S), (InterfaceC0555Fi0) this.Q, c7639sQ, iE5);
                break;
            case 12:
                Y83.f((String) this.S, (ZA2) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_UINT32_VALUE:
                DA2.a((ZA2) this.S, (InterfaceC0555Fi0) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            case TYPE_ENUM_VALUE:
                int iE6 = Gf3.e(this.R | 1);
                Qb3.b((ED2) this.S, (C6742p4) ((InterfaceC0139Bi0) this.Q), c7639sQ, iE6);
                break;
            case TYPE_SFIXED32_VALUE:
                ((OE2) this.S).a(this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
            default:
                Kf3.e((EnumC4161fQ2) this.S, (InterfaceC3170bi1) this.Q, c7639sQ, Gf3.e(this.R | 1));
                break;
        }
        return UG2.a;
    }
}
