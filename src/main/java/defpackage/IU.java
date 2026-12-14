package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IU extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3738dq2 T;
    public final /* synthetic */ C4901iA2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IU(C3738dq2 c3738dq2, C4901iA2 c4901iA2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3738dq2;
        this.U = c4901iA2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((IU) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new IU(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C7655sU c7655sU = new C7655sU(this.U, 1);
            this.S = 1;
            if (AbstractC4286ft2.d(this.T, null, c7655sU, this, 7) == xu) {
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
