package defpackage;

/* JADX INFO: renamed from: q22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7003q22 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ S72 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7003q22(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, S72 s72, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.S = s72;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                Fh3.c(this.R, false);
                if (((Boolean) this.T.getValue()).booleanValue()) {
                    Fh3.d(this.U, true);
                    AbstractC5030if3.f(this.Q, null, 0, new C6735p22(this.S, null), 3);
                } else {
                    this.V.setValue(EnumC8612w3.O);
                    this.W.setValue(EnumC8344v3.O);
                }
                break;
            default:
                this.R.setValue(Boolean.TRUE);
                S72 s72 = this.S;
                C8074u22 c8074u22 = new C8074u22(s72, null);
                WU wu = this.Q;
                AbstractC5030if3.f(wu, null, 0, c8074u22, 3);
                if (((EnumC8612w3) this.T.getValue()) == EnumC8612w3.O) {
                    Fh3.d(this.U, true);
                    Fh3.c(this.V, false);
                    AbstractC5030if3.f(wu, null, 0, new C8342v22(s72, null), 3);
                    this.W.setValue(null);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7003q22(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, S72 s72, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = s72;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.V = interfaceC6123mk4;
        this.W = interfaceC6123mk5;
    }
}
