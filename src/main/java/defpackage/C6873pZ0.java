package defpackage;

/* JADX INFO: renamed from: pZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6873pZ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WM0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6873pZ0(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6873pZ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6873pZ0 c6873pZ0 = new C6873pZ0(this.U, interfaceC4174fU);
        c6873pZ0.T = obj;
        return c6873pZ0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WM0 wm0 = this.U;
                this.S = 1;
                if (wm0.z(this) == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
