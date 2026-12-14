package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: e81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3818e81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3818e81(MayaForegroundService mayaForegroundService, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3818e81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3818e81(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        MayaForegroundService mayaForegroundService = this.T;
        if (i == 0) {
            Gg3.i(obj);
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
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        if (c3937eb1 != null) {
            C3937eb1.z0(c3937eb1, this.U, true, false, 4);
        }
        String str = this.V;
        if (str != null && !AbstractC8011tn2.o(str)) {
            UH0 uh0 = UH0.a;
            UH0.e(str);
        }
        return ug2;
    }
}
