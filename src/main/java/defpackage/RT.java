package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RT extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C2836aU U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RT(C2836aU c2836aU, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2836aU;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RT) r((InterfaceC4174fU) obj2, (C3738dq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        RT rt = new RT(this.U, interfaceC4174fU);
        rt.T = obj;
        return rt;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C3738dq2 c3738dq2 = (C3738dq2) this.T;
            I i2 = new I(this.U, 18);
            this.S = 1;
            Object objD = B93.d(c3738dq2, new ST(i2, null), this);
            if (objD != xu) {
                objD = ug2;
            }
            if (objD == xu) {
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
