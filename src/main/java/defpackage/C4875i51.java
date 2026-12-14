package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: i51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4875i51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C1172Lg1 U;
    public final /* synthetic */ EnumC3210bs0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4875i51(MayaForegroundService mayaForegroundService, C1172Lg1 c1172Lg1, EnumC3210bs0 enumC3210bs0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = c1172Lg1;
        this.V = enumC3210bs0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4875i51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4875i51(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        C3937eb1 c3937eb1;
        XU xu = XU.O;
        int i = this.S;
        MayaForegroundService mayaForegroundService = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            str = (String) obj;
            if (str != null && (c3937eb1 = mayaForegroundService.P) != null) {
                C3937eb1.z0(c3937eb1, str, false, false, 6);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        this.S = 1;
        if (MayaForegroundService.q1(mayaForegroundService, this) == xu) {
            return xu;
        }
        this.S = 2;
        obj = MayaForegroundService.c0(mayaForegroundService, this.U, this.V, this);
        if (obj == xu) {
            return xu;
        }
        str = (String) obj;
        if (str != null) {
            C3937eb1.z0(c3937eb1, str, false, false, 6);
        }
        return UG2.a;
    }
}
