package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KU extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0937Iz2 U;
    public final /* synthetic */ C4901iA2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KU(InterfaceC0937Iz2 interfaceC0937Iz2, C4901iA2 c4901iA2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0937Iz2;
        this.V = c4901iA2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((KU) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        KU ku = new KU(this.U, this.V, interfaceC4174fU);
        ku.T = obj;
        return ku;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            JU ju = new JU((C3738dq2) this.T, this.U, this.V, null);
            this.S = 1;
            if (AbstractC8746wY2.h(ju, this) == xu) {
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
