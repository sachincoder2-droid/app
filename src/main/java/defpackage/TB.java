package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TB extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TB(WU wu, String str, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = str;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new SB(this.R, this.S, null), 3);
                break;
            case 1:
                AbstractC5030if3.f(this.Q, null, 0, new C3368cT0(this.R, this.S, null), 3);
                break;
            case 2:
                AbstractC5030if3.f(this.Q, null, 0, new C2790aI1(this.R, this.S, null), 3);
                break;
            default:
                AbstractC5030if3.f(this.Q, null, 0, new C2000Tf2(this.R, this.S, null), 3);
                break;
        }
        return UG2.a;
    }
}
