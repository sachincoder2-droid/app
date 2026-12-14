package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RX0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5730lH1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RX0(C5730lH1 c5730lH1, int i) {
        super(1);
        this.P = i;
        this.Q = c5730lH1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return new QX0(this.Q, 0);
            default:
                C5730lH1 c5730lH1 = this.Q;
                AbstractC5030if3.f(c5730lH1.v, null, 0, new AG1(c5730lH1, null), 3);
                return new QX0(c5730lH1, 1);
        }
    }
}
