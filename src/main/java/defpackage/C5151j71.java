package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: j71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5151j71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5151j71(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5151j71 c5151j71 = (C5151j71) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5151j71.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5151j71(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
        Gg3.i(obj);
        GD0 gd0 = MayaForegroundService.T5;
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.getClass();
        String strI2 = MayaForegroundService.I2("serviceNameOnlyBack", new C5911ly1[0]);
        if (strI2 != null && (c3937eb1 = mayaForegroundService.P) != null) {
            C3937eb1.z0(c3937eb1, strI2, false, false, 6);
        }
        return UG2.a;
    }
}
