package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: v51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8356v51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8356v51(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8356v51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8356v51(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        MayaForegroundService mayaForegroundService = this.T;
        if (i == 0) {
            Gg3.i(obj);
            if (mayaForegroundService.P == null) {
                return ug2;
            }
            this.S = 1;
            if (mayaForegroundService.B1(6000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5911ly1[] c5911ly1Arr = {new C5911ly1("line", this.U)};
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        String strI2 = MayaForegroundService.I2("serviceSmartHome", c5911ly1Arr);
        if (strI2 != null && (c3937eb1 = mayaForegroundService.P) != null) {
            C3937eb1.z0(c3937eb1, strI2, false, false, 6);
        }
        return ug2;
    }
}
