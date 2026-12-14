package defpackage;

/* JADX INFO: renamed from: wi0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8792wi0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 2;
    public final /* synthetic */ C3971ei0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8792wi0(WU wu, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, String str, C3971ei0 c3971ei0, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.U = wu;
        this.R = interfaceC6123mk1;
        this.T = c5730lH1;
        this.S = str;
        this.Q = c3971ei0;
        this.V = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.R.setValue(null);
                C3971ei0 c3971ei0 = this.Q;
                V93.d(this.U, this.V, AbstractC1329Mu.h("friend:", c3971ei0.a), new C8524vi0(this.T, c3971ei0, this.S, (InterfaceC4174fU) null));
                break;
            case 1:
                this.R.setValue(null);
                C3971ei0 c3971ei1 = this.Q;
                V93.d(this.U, this.V, AbstractC1329Mu.h("friend:", c3971ei1.a), new C8524vi0(this.S, this.T, c3971ei1, (InterfaceC4174fU) null));
                break;
            default:
                this.R.setValue(0);
                AbstractC5030if3.f(this.U, null, 0, new AF1(this.T, this.S, this.Q, this.V, null), 3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8792wi0(C3971ei0 c3971ei0, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, String str, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = c3971ei0;
        this.R = interfaceC6123mk1;
        this.T = c5730lH1;
        this.S = str;
        this.U = c3639dU;
        this.V = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8792wi0(C3971ei0 c3971ei0, InterfaceC6123mk1 interfaceC6123mk1, String str, C5730lH1 c5730lH1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = c3971ei0;
        this.R = interfaceC6123mk1;
        this.S = str;
        this.T = c5730lH1;
        this.U = c3639dU;
        this.V = interfaceC6123mk2;
    }
}
