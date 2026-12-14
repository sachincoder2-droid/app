package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A9 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0659Gi0 U;
    public final /* synthetic */ C9274yW2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A9(E9 e9, C9274yW2 c9274yW2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = e9;
        this.V = c9274yW2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((A9) r((InterfaceC4174fU) obj2, (IU0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        A9 a9 = new A9((E9) this.U, this.V, interfaceC4174fU);
        a9.T = obj;
        return a9;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            IU0 iu0 = (IU0) this.T;
            D9 d9 = (D9) this.V.n;
            this.S = 1;
            if (this.U.i(d9, iu0, this) == xu) {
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
