package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: g81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4354g81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4354g81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4354g81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4354g81(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            MayaForegroundService mayaForegroundService = this.T;
            this.S = 1;
            obj = MayaForegroundService.i(15000L, this, mayaForegroundService);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        UG2 ug2 = UG2.a;
        if (!zBooleanValue) {
            return ug2;
        }
        C7176qg1 c7176qg1 = C7176qg1.a;
        if (C7176qg1.j > 0) {
            return ug2;
        }
        MayaForegroundService mayaForegroundService2 = this.T;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService2.getClass();
        String strI2 = MayaForegroundService.I2("serviceWakeHello", new C5911ly1[0]);
        if (strI2 != null && (c3937eb1 = this.T.P) != null) {
            C3937eb1.z0(c3937eb1, strI2, false, false, 6);
        }
        return ug2;
    }
}
