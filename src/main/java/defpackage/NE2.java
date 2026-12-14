package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NE2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public float S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ OE2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NE2(OE2 oe2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = oe2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((NE2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        NE2 ne2 = new NE2(this.V, interfaceC4174fU);
        ne2.U = obj;
        return ne2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        float fG;
        WU wu;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            WU wu2 = (WU) this.U;
            fG = AbstractC3013b73.g(wu2.i());
            wu = wu2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fG = this.S;
            wu = (WU) this.U;
            Gg3.i(obj);
        }
        while (AbstractC8746wY2.j(wu)) {
            C3996eo0 c3996eo0 = new C3996eo0(this.V, fG, 3);
            this.U = wu;
            this.S = fG;
            this.T = 1;
            if (X53.a(h()).k0(c3996eo0, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
