package defpackage;

/* JADX INFO: renamed from: Do0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0371Do0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC3170bi1 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0371Do0(String str, InterfaceC0035Ai0 interfaceC0035Ai0, String str2, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.Q = str;
        this.R = interfaceC0035Ai0;
        this.S = str2;
        this.T = interfaceC3170bi1;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                AbstractC7956tb3.l(iE, (C7639sQ) obj, this.R, this.T, this.Q, this.S);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                String str = this.Q;
                AbstractC9564zb3.f(iE2, (C7639sQ) obj, this.R, this.T, str, this.S);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0371Do0(String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, int i) {
        super(2);
        this.Q = str;
        this.S = str2;
        this.R = interfaceC0035Ai0;
        this.T = interfaceC3170bi1;
        this.U = i;
    }
}
