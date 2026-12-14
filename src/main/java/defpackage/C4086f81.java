package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: f81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4086f81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4086f81(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4086f81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4086f81(interfaceC4174fU, this.T, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C3937eb1 c3937eb1;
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
        if (((Boolean) obj).booleanValue() && (c3937eb1 = mayaForegroundService.P) != null) {
            C3937eb1.z0(c3937eb1, this.U, false, false, 6);
        }
        return UG2.a;
    }
}
