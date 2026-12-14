package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class US extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C3326cI2 U;
    public final /* synthetic */ WS V;
    public final /* synthetic */ InterfaceC1425Ns W;
    public final /* synthetic */ SD0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public US(C3326cI2 c3326cI2, WS ws, InterfaceC1425Ns interfaceC1425Ns, SD0 sd0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3326cI2;
        this.V = ws;
        this.W = interfaceC1425Ns;
        this.X = sd0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((US) r((InterfaceC4174fU) obj2, (C8337v12) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        US us = new US(this.U, this.V, this.W, this.X, interfaceC4174fU);
        us.T = obj;
        return us;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C8337v12 c8337v12 = (C8337v12) this.T;
            WS ws = this.V;
            InterfaceC1425Ns interfaceC1425Ns = this.W;
            float fQ0 = WS.Q0(ws, interfaceC1425Ns);
            C3326cI2 c3326cI2 = this.U;
            c3326cI2.e = fQ0;
            A1 a1 = new A1(ws, this.X, c8337v12, 12);
            C4595h3 c4595h3 = new C4595h3(ws, c3326cI2, interfaceC1425Ns, 16);
            this.S = 1;
            if (c3326cI2.a(a1, c4595h3, this) == xu) {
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
