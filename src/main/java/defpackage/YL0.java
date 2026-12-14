package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YL0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ ZL0 T;
    public final /* synthetic */ InterfaceC0555Fi0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YL0(ZL0 zl0, C9560zb c9560zb, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = zl0;
        this.U = c9560zb;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((YL0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new YL0(this.T, (C9560zb) this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
            throw new C6288nN();
        }
        Gg3.i(obj);
        this.S = 1;
        AbstractC7865tF1.b(this.T, (C9560zb) this.U, this);
        return xu;
    }
}
