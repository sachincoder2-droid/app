package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P91 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P91(String str, long j, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = str;
        this.R = j;
        this.S = interfaceC0035Ai0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                long j = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.S;
                AbstractC9137y03.c(this.Q, j, interfaceC0035Ai0, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                long j2 = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.S;
                AbstractC7534s13.g(this.Q, j2, interfaceC0035Ai1, (C7639sQ) obj, iE2);
                break;
            case 2:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                long j3 = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai2 = this.S;
                AbstractC8051tx2.j(this.Q, j3, interfaceC0035Ai2, (C7639sQ) obj, iE3);
                break;
            default:
                ((Number) obj2).intValue();
                int iE4 = Gf3.e(this.T | 1);
                long j4 = this.R;
                InterfaceC0035Ai0 interfaceC0035Ai3 = this.S;
                Qg3.e(this.Q, j4, interfaceC0035Ai3, (C7639sQ) obj, iE4);
                break;
        }
        return UG2.a;
    }
}
