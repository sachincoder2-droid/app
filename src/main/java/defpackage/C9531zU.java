package defpackage;

/* JADX INFO: renamed from: zU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9531zU extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0490Es T;
    public final /* synthetic */ C6775pA2 U;
    public final /* synthetic */ C3875eM0 V;
    public final /* synthetic */ HA2 W;
    public final /* synthetic */ InterfaceC2247Vp1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9531zU(C0490Es c0490Es, C6775pA2 c6775pA2, C3875eM0 c3875eM0, HA2 ha2, InterfaceC2247Vp1 interfaceC2247Vp1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0490Es;
        this.U = c6775pA2;
        this.V = c3875eM0;
        this.W = ha2;
        this.X = interfaceC2247Vp1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9531zU) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9531zU(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C6298nP1 c6298nP1B;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            C0729Gz2 c0729Gz2 = this.V.a;
            GA2 ga2 = this.W.a;
            this.S = 1;
            int iD = this.X.d(SA2.d(this.U.b));
            if (iD < ga2.a.a.O.length()) {
                c6298nP1B = ga2.b(iD);
            } else {
                c6298nP1B = iD != 0 ? ga2.b(iD - 1) : new C6298nP1(0.0f, 0.0f, 1.0f, (int) (AbstractC1456Nz2.a(c0729Gz2.b, c0729Gz2.g, c0729Gz2.h, AbstractC1456Nz2.a, 1) & 4294967295L));
            }
            Object objA = this.T.a(c6298nP1B, this);
            if (objA != xu) {
                objA = ug2;
            }
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return ug2;
    }
}
