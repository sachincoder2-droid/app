package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C3971ei0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AF1(C5730lH1 c5730lH1, String str, C3971ei0 c3971ei0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = str;
        this.W = c3971ei0;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AF1(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C3971ei0 c3971ei0 = this.W;
            String str = c3971ei0 != null ? c3971ei0.b : null;
            if (str == null) {
                str = "";
            }
            XI1 xi1 = new XI1(this.V, str);
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = this.U.g(xi1, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((SF1) ((((SF1) obj) instanceof QF1) ^ true ? obj : null));
        return UG2.a;
    }
}
