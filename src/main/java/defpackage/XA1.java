package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ HA1 T;
    public final /* synthetic */ C9185yA1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XA1(HA1 ha1, C9185yA1 c9185yA1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ha1;
        this.U = c9185yA1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new XA1(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.U.a;
            this.S = 1;
            HA1 ha1 = this.T;
            ha1.getClass();
            Object objB = ha1.b(new C2237Vn(str, 14), this);
            if (objB != xu) {
                objB = ug2;
            }
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
