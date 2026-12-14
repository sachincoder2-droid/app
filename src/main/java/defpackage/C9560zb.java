package defpackage;

/* JADX INFO: renamed from: zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9560zb extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0139Bi0 U;
    public final /* synthetic */ C0006Ab V;
    public final /* synthetic */ ZL0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9560zb(Q2 q2, C0006Ab c0006Ab, ZL0 zl0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = q2;
        this.V = c0006Ab;
        this.W = zl0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C9560zb) r((InterfaceC4174fU) obj2, (InterfaceC8401vF1) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9560zb c9560zb = new C9560zb((Q2) this.U, this.V, this.W, interfaceC4174fU);
        c9560zb.T = obj;
        return c9560zb;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C9292yb c9292yb = new C9292yb((InterfaceC8401vF1) this.T, (Q2) this.U, this.V, this.W, null);
            this.S = 1;
            if (AbstractC8746wY2.h(c9292yb, this) == xu) {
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
