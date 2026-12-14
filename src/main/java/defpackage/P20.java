package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P20 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0555Fi0 U;
    public final /* synthetic */ S20 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P20(F20 f20, S20 s20, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = f20;
        this.V = s20;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((P20) r((InterfaceC4174fU) obj2, (F9) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        P20 p20 = new P20((F20) this.U, this.V, interfaceC4174fU);
        p20.T = obj;
        return p20;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C1 c1 = new C1(24, (F9) this.T, this.V);
            this.S = 1;
            if (this.U.j(c1, this) == xu) {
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
