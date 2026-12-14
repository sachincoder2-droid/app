package defpackage;

/* JADX INFO: renamed from: vv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8579vv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WM0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8579vv2(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8579vv2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C8579vv2 c8579vv2 = new C8579vv2(this.U, interfaceC4174fU);
        c8579vv2.T = obj;
        return c8579vv2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WM0 wm0 = this.U;
                this.S = 1;
                obj = wm0.t(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            nu1 = bool;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return nu1 instanceof NU1 ? Boolean.FALSE : nu1;
    }
}
