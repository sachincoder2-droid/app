package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TH1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C5730lH1 R;
    public final /* synthetic */ FW1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TH1(C3639dU c3639dU, C5730lH1 c5730lH1, FW1 fw1, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = c3639dU;
        this.R = c5730lH1;
        this.S = fw1;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new SH1(this.R, this.S, this.T, null), 3);
                break;
            case 1:
                AbstractC5030if3.f(this.Q, null, 0, new UH1(this.R, this.S, this.T, null), 3);
                break;
            default:
                AbstractC5030if3.f(this.Q, null, 0, new VH1(this.R, this.S, this.T, null), 3);
                break;
        }
        return UG2.a;
    }
}
