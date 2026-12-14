package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OA1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C5434kA1 R;
    public final /* synthetic */ KA1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OA1(C3639dU c3639dU, C5434kA1 c5434kA1, KA1 ka1, int i) {
        super(0);
        this.P = i;
        this.Q = c3639dU;
        this.R = c5434kA1;
        this.S = ka1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new NA1(this.R, this.S, null), 3);
                break;
            case 1:
                AbstractC5030if3.f(this.Q, null, 0, new PA1(this.R, this.S, null), 3);
                break;
            case 2:
                AbstractC5030if3.f(this.Q, null, 0, new QA1(this.R, this.S, null), 3);
                break;
            default:
                AbstractC5030if3.f(this.Q, null, 0, new RA1(this.R, this.S, null), 3);
                break;
        }
        return UG2.a;
    }
}
