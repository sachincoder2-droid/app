package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class T4 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ S72 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T4(String str, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72, int i) {
        super(0);
        this.P = i;
        this.Q = str;
        this.R = c3639dU;
        this.S = interfaceC6123mk1;
        this.T = s72;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                String str = this.Q;
                interfaceC6123mk1.setValue(str);
                AbstractC5030if3.f(this.R, null, 0, new S4(this.T, str, null), 3);
                break;
            case 1:
                InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                String str2 = this.Q;
                interfaceC6123mk2.setValue(str2);
                AbstractC5030if3.f(this.R, null, 0, new B82(this.T, str2, null), 3);
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk3 = this.S;
                String str3 = this.Q;
                interfaceC6123mk3.setValue(str3);
                AbstractC5030if3.f(this.R, null, 0, new D82(this.T, str3, null), 3);
                break;
        }
        return UG2.a;
    }
}
