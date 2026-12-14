package defpackage;

/* JADX INFO: renamed from: cw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3493cw0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ String S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3493cw0(C6986pz0 c6986pz0, String str, InterfaceC3170bi1 interfaceC3170bi1, long j, int i, int i2) {
        super(2);
        this.U = c6986pz0;
        this.S = str;
        this.V = interfaceC3170bi1;
        this.R = j;
        this.Q = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.Q | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.V;
                long j = this.R;
                AbstractC3760dw0.a((C6986pz0) this.U, this.S, interfaceC3170bi1, j, (C7639sQ) obj, iE, this.T);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                String str = this.S;
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.V;
                AbstractC7534s13.d((JJ2) this.U, this.Q, this.R, str, interfaceC0035Ai0, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3493cw0(JJ2 jj2, int i, long j, String str, InterfaceC0035Ai0 interfaceC0035Ai0, int i2) {
        super(2);
        this.U = jj2;
        this.Q = i;
        this.R = j;
        this.S = str;
        this.V = interfaceC0035Ai0;
        this.T = i2;
    }
}
