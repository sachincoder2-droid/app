package defpackage;

/* JADX INFO: renamed from: pT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6849pT0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3632dS0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6849pT0(C3632dS0 c3632dS0, String str, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, int i, int i2) {
        super(2);
        this.P = i2;
        this.Q = c3632dS0;
        this.R = str;
        this.S = str2;
        this.T = interfaceC0035Ai0;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.U | 1);
                String str = this.S;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.T;
                AbstractC0762Hi.e(this.Q, this.R, str, interfaceC0035Ai0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.U | 1);
                String str2 = this.S;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.T;
                AbstractC0762Hi.e(this.Q, this.R, str2, interfaceC0035Ai1, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }
}
