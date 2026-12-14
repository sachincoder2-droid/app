package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AV1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C8197uV1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AV1(C8197uV1 c8197uV1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c8197uV1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((AV1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new AV1(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(4000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2544Yl2 c2544Yl2 = BV1.b;
        if (AbstractC2894ag3.b(c2544Yl2.getValue(), this.T)) {
            C9001xV1 c9001xV1 = C9001xV1.a;
            c2544Yl2.getClass();
            c2544Yl2.j(null, c9001xV1);
        }
        return UG2.a;
    }
}
