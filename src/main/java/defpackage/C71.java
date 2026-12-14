package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class C71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ WM0 T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C71(WM0 wm0, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = wm0;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C71(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        WM0 wm0 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            B71 b71 = new B71(wm0, null);
            this.S = 1;
            obj = AbstractC6885pb3.q(120000L, b71, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        XM0 xm0 = (XM0) obj;
        UG2 ug2 = UG2.a;
        if (xm0 == null || !wm0.s() || (c3937eb1 = (mayaForegroundService = this.U).P) == null) {
            return ug2;
        }
        AbstractC3806e6.c("LEASE licence landed mid-session -> asking now");
        mayaForegroundService.B3.s(ug2);
        String strI2 = MayaForegroundService.I2("serviceLicenseActive", new C5911ly1[0]);
        if (strI2 != null) {
            c3937eb1.A0(strI2);
        }
        return ug2;
    }
}
