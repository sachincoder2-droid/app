package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UR0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ long U;
    public final /* synthetic */ PN1 V;
    public final /* synthetic */ C2505Yc W;
    public final /* synthetic */ C8322uy1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UR0(long j, XW2 xw2, C2505Yc c2505Yc, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = j;
        this.V = xw2;
        this.W = c2505Yc;
        this.X = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UR0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        UR0 ur0 = new UR0(this.U, (XW2) this.V, this.W, this.X, interfaceC4174fU);
        ur0.T = obj;
        return ur0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        SD0 sd0F;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                sd0F = (SD0) this.T;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        sd0F = AbstractC5030if3.f((WU) this.T, null, 0, new TR0(this.W, null), 3);
        while (System.currentTimeMillis() - this.U < 770) {
            int iG = this.V.g(1, 7);
            C3208br2 c3208br2 = XR0.a;
            this.X.i(iG);
            this.T = sd0F;
            this.S = 1;
            if (R03.b(85L, this) == xu) {
                return xu;
            }
        }
        this.T = null;
        this.S = 2;
        if (sd0F.O(this) == xu) {
            return xu;
        }
        return UG2.a;
    }
}
