package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9644zu T;
    public final /* synthetic */ C5625ku U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QW0(C9644zu c9644zu, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9644zu;
        this.U = c5625ku;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((QW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new QW0(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            long j = this.U.a;
            this.S = 1;
            C9644zu c9644zu = this.T;
            c9644zu.getClass();
            if (AbstractC5030if3.h(AbstractC5651l00.b, new C9108xu(c9644zu, j, null), this) == xu) {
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
