package defpackage;

/* JADX INFO: renamed from: x22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8878x22 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ S72 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8878x22(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, S72 s72) {
        super(1);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = s72;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new C8610w22(this.U, ((Number) obj).intValue(), this.R, this.S, null), 3);
                this.T.setValue(EnumC8344v3.Q);
                break;
            default:
                String str = (String) obj;
                this.R.setValue(str);
                boolean z = !((Boolean) this.S.getValue()).booleanValue() && AbstractC2795aJ2.d(str);
                this.T.setValue(Boolean.valueOf(z));
                if (!z) {
                    AbstractC5030if3.f(this.Q, null, 0, new A82(this.U, str, null), 3);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8878x22(C3639dU c3639dU, S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(1);
        this.Q = c3639dU;
        this.U = s72;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
    }
}
