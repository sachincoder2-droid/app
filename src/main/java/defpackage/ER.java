package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ER extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8179uR T;
    public final /* synthetic */ C8715wR U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ER(C8179uR c8179uR, C8715wR c8715wR, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8179uR;
        this.U = c8715wR;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((ER) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new ER(this.T, this.U, this.V, this.W, this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objI;
        XU xu = XU.O;
        int i = this.S;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        InterfaceC6123mk1 interfaceC6123mk2 = this.V;
        if (i == 0) {
            Gg3.i(obj);
            AbstractC5312ji3.l(interfaceC6123mk2, true);
            interfaceC6123mk1.setValue(null);
            String str = (String) this.X.getValue();
            this.S = 1;
            objI = this.T.i(this.U, str, this);
            if (objI == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            objI = ((OU1) obj).O;
        }
        if (!(objI instanceof NU1)) {
            AbstractC5312ji3.l(interfaceC6123mk2, false);
            this.Y.a();
        }
        Throwable thA = OU1.a(objI);
        if (thA != null) {
            AbstractC5312ji3.l(interfaceC6123mk2, false);
            interfaceC6123mk1.setValue(thA.getMessage());
        }
        return UG2.a;
    }
}
