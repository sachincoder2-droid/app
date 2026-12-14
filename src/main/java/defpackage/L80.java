package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class L80 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0035Ai0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L80(EU eu, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = eu;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((L80) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        L80 l80 = new L80((EU) this.U, interfaceC4174fU);
        l80.T = obj;
        return l80;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            K80 k80 = new K80((EU) this.U, null);
            this.S = 1;
            if (B93.d(c3738dq2, k80, this) == xu) {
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
