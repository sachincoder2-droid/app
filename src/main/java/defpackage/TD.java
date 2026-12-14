package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TD extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6986pz0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ long S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TD(C6986pz0 c6986pz0, String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c6986pz0;
        this.R = str;
        this.S = j;
        this.T = interfaceC0035Ai0;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                Sg3.a(this.Q, this.R, this.S, this.T, (C7639sQ) obj, Gf3.e(this.U | 1));
                break;
            default:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                long j = this.S;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.T;
                Jg3.a(this.Q, this.R, j, interfaceC0035Ai0, (C7639sQ) obj, iE);
                break;
        }
        return UG2.a;
    }
}
