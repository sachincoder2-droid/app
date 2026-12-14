package defpackage;

/* JADX INFO: renamed from: cc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3405cc extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3405cc(JJ1 jj1, InterfaceC0035Ai0 interfaceC0035Ai0, KJ1 kj1, JN jn, int i, int i2) {
        super(2);
        this.P = 0;
        this.T = jj1;
        this.Q = interfaceC0035Ai0;
        this.U = kj1;
        this.V = jn;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) throws Throwable {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                int i = this.S;
                JN jn = (JN) ((InterfaceC0555Fi0) this.V);
                AbstractC4208fc.a((JJ1) this.T, this.Q, (KJ1) this.U, jn, (C7639sQ) obj, iE, i);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                String str = (String) this.V;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q;
                AbstractC8492vb3.j((String) this.T, (InterfaceC3170bi1) this.U, str, interfaceC0035Ai0, (C7639sQ) obj, iE2, this.S);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.R | 1);
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.V;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.Q;
                D63.c((S72) this.T, (C0265Cn2) this.U, interfaceC0139Bi0, interfaceC0035Ai1, (C7639sQ) obj, iE3, this.S);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3405cc(Object obj, Object obj2, Object obj3, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
        this.Q = interfaceC0035Ai0;
        this.R = i;
        this.S = i2;
    }
}
