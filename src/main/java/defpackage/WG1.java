package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class WG1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ int U;
    public final /* synthetic */ InterfaceC4414gN V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WG1(C5730lH1 c5730lH1, int i, C4682hN c4682hN, int i2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5730lH1;
        this.U = i;
        this.V = c4682hN;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WG1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WG1(this.T, this.U, (C4682hN) this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            VG1 vg1 = new VG1((C4682hN) this.V, null);
            this.S = 1;
            obj = AbstractC6885pb3.q(10000L, vg1, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        SF1 sf1 = (SF1) obj;
        if (sf1 == null) {
            sf1 = PF1.b;
        }
        C5730lH1 c5730lH1 = this.T;
        c5730lH1.T.remove(new Integer(this.U));
        AbstractC5030if3.f(c5730lH1.v, null, 0, new UG1(this.W, c5730lH1, sf1, null), 3);
        return UG2.a;
    }
}
