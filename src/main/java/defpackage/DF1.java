package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DF1(C5730lH1 c5730lH1, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5730lH1;
        this.V = str;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DF1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DF1(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            InterfaceC6123mk1 interfaceC6123mk2 = this.W;
            this.S = interfaceC6123mk2;
            this.T = 1;
            C7592sE0 c7592sE0 = C5730lH1.Y;
            C5730lH1 c5730lH1 = this.U;
            c5730lH1.getClass();
            Object objI = C5730lH1.i(c5730lH1, 0L, new C7081qK0(this.V, null), this, 3);
            if (objI == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
            obj = objI;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        interfaceC6123mk1.setValue((SF1) obj);
        this.X.setValue(2);
        return UG2.a;
    }
}
