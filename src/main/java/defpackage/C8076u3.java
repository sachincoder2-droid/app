package defpackage;

/* JADX INFO: renamed from: u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8076u3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8076u3(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC0035Ai1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int iE = Gf3.e(this.S | 1);
                G83.d(this.Q, (C8653wB1) this.R, c7639sQ, iE);
                break;
            case 1:
                G83.e(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 2:
                int iE2 = Gf3.e(this.S | 1);
                L83.f((XZ0) this.Q, this.R, c7639sQ, iE2);
                break;
            case 3:
                AbstractC3137bb3.h(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 4:
                AbstractC4207fb3.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 5:
                int iE3 = Gf3.e(this.S | 1);
                AbstractC9264yU0.b((C6727p1) this.Q, this.R, c7639sQ, iE3);
                break;
            case 6:
                M90.b((C1833Rq) this.Q, (KZ0) this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            case 7:
                int iE4 = Gf3.e(this.S | 1);
                M90.g(this.Q, (KZ0) this.R, c7639sQ, iE4);
                break;
            case 8:
                int iE5 = Gf3.e(this.S | 1);
                AbstractC2190Vb0.b((XZ0) this.Q, this.R, c7639sQ, iE5);
                break;
            case 9:
                Kf3.b(this.Q, this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
            default:
                D03.b((TZ0) this.Q, (TZ0) this.R, c7639sQ, Gf3.e(this.S | 1));
                break;
        }
        return UG2.a;
    }
}
