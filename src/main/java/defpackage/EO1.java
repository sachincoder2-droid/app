package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EO1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0659Gi0 U;
    public final /* synthetic */ InterfaceC6114mi1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EO1(GO1 go1, InterfaceC6114mi1 interfaceC6114mi1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = go1;
        this.V = interfaceC6114mi1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EO1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        EO1 eo1 = new EO1((GO1) this.U, this.V, interfaceC4174fU);
        eo1.T = obj;
        return eo1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.T;
            this.S = 1;
            if (this.U.i(wu, this.V, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
