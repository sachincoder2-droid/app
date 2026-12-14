package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: j21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5126j21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C5109iz T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5126j21(C5109iz c5109iz, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5109iz;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5126j21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5126j21(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String strI2;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            C5911ly1[] c5911ly1Arr = {new C5911ly1("result", ((C1761Qy) obj).b)};
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService = this.U;
            mayaForegroundService.getClass();
            strI2 = MayaForegroundService.I2("serviceVideoLimit", c5911ly1Arr);
            if (strI2 != null && (c3937eb1 = mayaForegroundService.P) != null) {
                C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        if (R03.b(600000L, this) == xu) {
            return xu;
        }
        C5109iz c5109iz = this.T;
        if (c5109iz.b != null) {
            this.S = 2;
            AX ax = AbstractC5651l00.a;
            obj = AbstractC5030if3.h(AbstractC8996xU0.a, new C4039ez(c5109iz, null), this);
            if (obj == xu) {
                return xu;
            }
            C5911ly1[] c5911ly1Arr2 = {new C5911ly1("result", ((C1761Qy) obj).b)};
            GD0 gd1 = MayaForegroundService.T5;
            MayaForegroundService mayaForegroundService2 = this.U;
            mayaForegroundService2.getClass();
            strI2 = MayaForegroundService.I2("serviceVideoLimit", c5911ly1Arr2);
            if (strI2 != null) {
                C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            }
        }
        return UG2.a;
    }
}
