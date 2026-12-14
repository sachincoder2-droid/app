package defpackage;

/* JADX INFO: renamed from: Xr1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2463Xr1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC0035Ai0 U;
    public final /* synthetic */ C3211bs1 V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2463Xr1(InterfaceC0035Ai0 interfaceC0035Ai0, C3211bs1 c3211bs1, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = interfaceC0035Ai0;
        this.V = c3211bs1;
        this.W = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2463Xr1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2463Xr1 c2463Xr1 = new C2463Xr1(this.U, this.V, this.W, interfaceC4174fU);
        c2463Xr1.T = obj;
        return c2463Xr1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        WU wu;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            wu = (WU) this.T;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wu = (WU) this.T;
            Gg3.i(obj);
        }
        while (AbstractC8746wY2.j(wu)) {
            if (((Boolean) this.U.a()).booleanValue()) {
                ((C7345rJ1) this.V.b).a(this.W);
                break;
            }
            this.T = wu;
            this.S = 1;
            if (R03.b(100L, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
