package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JV0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ VV0 Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ C3644dV0 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ JV0(VV0 vv0, C3639dU c3639dU, C3644dV0 c3644dV0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, int i) {
        super(1);
        this.P = i;
        this.Q = vv0;
        this.R = c3639dU;
        this.S = c3644dV0;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                String str = (String) obj;
                VV0 vv0 = this.Q;
                vv0.l(str);
                vv0.j(str);
                AbstractC5030if3.f(this.R, null, 0, new IV0(this.S, this.T, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, this.W, this.X, this.Y, null), 3);
                break;
            default:
                this.Q.k((String) obj);
                AbstractC5030if3.f(this.R, null, 0, new LV0(this.S, this.T, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.V, this.W, this.X, this.Y, null), 3);
                break;
        }
        return UG2.a;
    }
}
