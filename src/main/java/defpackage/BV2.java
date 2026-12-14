package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BV2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC2336Wl2 T;
    public final /* synthetic */ C7989ti1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BV2(InterfaceC2336Wl2 interfaceC2336Wl2, C7989ti1 c7989ti1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC2336Wl2;
        this.U = c7989ti1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((BV2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new BV2(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C8488vb c8488vb = new C8488vb(this.U, 9);
            this.S = 1;
            if (this.T.b(c8488vb, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        throw new C6288nN();
    }
}
