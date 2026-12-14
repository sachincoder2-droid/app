package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class E81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((E81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        E81 e81 = new E81(this.T, interfaceC4174fU);
        e81.S = obj;
        return e81;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C3937eb1 c3937eb1 = this.T.P;
        UG2 ug2 = UG2.a;
        if (c3937eb1 == null) {
            return ug2;
        }
        C5911ly1 c5911ly1C2 = MayaForegroundService.C2();
        if (AbstractC2894ag3.b(this.T.f4, c5911ly1C2)) {
            return ug2;
        }
        this.T.f4 = c5911ly1C2;
        this.T.getClass();
        String strD2 = MayaForegroundService.D2(true);
        if (strD2 == null) {
            return ug2;
        }
        MayaForegroundService mayaForegroundService = this.T;
        C5911ly1[] c5911ly1Arr = {new C5911ly1("modes", strD2)};
        mayaForegroundService.getClass();
        String strI2 = MayaForegroundService.I2("serviceModesNow", c5911ly1Arr);
        if (strI2 == null) {
            return ug2;
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("MODES told name=" + (((Boolean) c5911ly1C2.O).booleanValue() ? 1 : 0) + " guard=" + (((Boolean) c5911ly1C2.P).booleanValue() ? 1 : 0));
        try {
            c3937eb1.A0(strI2);
        } catch (Throwable unused) {
        }
        return ug2;
    }
}
