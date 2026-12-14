package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class F21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F21(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((F21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new F21(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MayaForegroundService mayaForegroundService = this.T;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (MayaForegroundService.q1(mayaForegroundService, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        String str = this.U;
        if (c3937eb1 == null || ((Boolean) MayaForegroundService.X6.getValue()).booleanValue()) {
            mayaForegroundService.Z2(str, "session went down while waiting");
        } else {
            C3937eb1.z0(c3937eb1, str, false, false, 6);
        }
        return UG2.a;
    }
}
