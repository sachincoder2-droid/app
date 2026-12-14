package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class PP0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C5730lH1 R;
    public final /* synthetic */ FW1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PP0(C3639dU c3639dU, C5730lH1 c5730lH1, FW1 fw1, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = c3639dU;
        this.R = c5730lH1;
        this.S = fw1;
        this.T = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.T;
                AbstractC5030if3.f(this.Q, null, 0, new OP0(this.R, (C3971ei0) obj, this.S, interfaceC6123mk1, null), 3);
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk2 = this.T;
                AbstractC5030if3.f(this.Q, null, 0, new QH1(this.R, this.S, (String) obj, interfaceC6123mk2, null), 3);
                break;
        }
        return UG2.a;
    }
}
