package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OB extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OB(WU wu, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new NB(2, null), 3);
                break;
            case 1:
                this.R.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new C7315rC(2, null), 3);
                break;
            case 2:
                this.R.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new C2833aT0(2, null), 3);
                break;
            case 3:
                this.R.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new C8456vT0(2, null), 3);
                break;
            case 4:
                this.R.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new YH1(2, null), 3);
                break;
            case 5:
                AbstractC5030if3.f(this.Q, null, 0, new C9549zY1(this.R, null), 3);
                break;
            default:
                this.R.setValue(Boolean.FALSE);
                AbstractC5030if3.f(this.Q, null, 0, new C1584Pf2(2, null), 3);
                break;
        }
        return UG2.a;
    }
}
