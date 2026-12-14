package defpackage;

/* JADX INFO: renamed from: ao, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2925ao extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ S72 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ C8322uy1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2925ao(int i, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, C8322uy1 c8322uy1, S72 s72) {
        super(1);
        this.P = i;
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = s72;
        this.T = interfaceC6123mk2;
        this.U = c8322uy1;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = interfaceC6123mk5;
        this.Y = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                this.R.setValue(bool);
                AbstractC5030if3.f(this.Q, null, 0, new C2653Zn(this.S, zBooleanValue, null), 3);
                AbstractC7158qc3.b(this.T, this.U, this.R, this.V, this.W, this.X, this.Y);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                this.R.setValue(bool2);
                AbstractC5030if3.f(this.Q, null, 0, new C3193bo(this.S, zBooleanValue2, null), 3);
                AbstractC7158qc3.b(this.T, this.U, this.V, this.R, this.W, this.X, this.Y);
                break;
            case 2:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue3 = bool3.booleanValue();
                this.R.setValue(bool3);
                AbstractC5030if3.f(this.Q, null, 0, new C3460co(this.S, zBooleanValue3, null), 3);
                AbstractC7158qc3.b(this.T, this.U, this.V, this.W, this.R, this.X, this.Y);
                break;
            case 3:
                Boolean bool4 = (Boolean) obj;
                boolean zBooleanValue4 = bool4.booleanValue();
                this.R.setValue(bool4);
                AbstractC5030if3.f(this.Q, null, 0, new C3995eo(this.S, zBooleanValue4, null), 3);
                AbstractC7158qc3.b(this.T, this.U, this.V, this.W, this.X, this.R, this.Y);
                break;
            default:
                Boolean bool5 = (Boolean) obj;
                boolean zBooleanValue5 = bool5.booleanValue();
                this.R.setValue(bool5);
                AbstractC5030if3.f(this.Q, null, 0, new C4263fo(this.S, zBooleanValue5, null), 3);
                AbstractC7158qc3.b(this.T, this.U, this.V, this.W, this.X, this.Y, this.R);
                break;
        }
        return UG2.a;
    }
}
