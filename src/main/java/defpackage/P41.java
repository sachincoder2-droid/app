package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class P41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((P41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        P41 p41 = new P41(this.U, interfaceC4174fU);
        p41.T = obj;
        return p41;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            }
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(30000L, this) == xu) {
                return xu;
            }
            MayaForegroundService mayaForegroundService = this.U;
            C7191qj1 c7191qj1 = C7191qj1.P;
            Context applicationContext = mayaForegroundService.getApplicationContext();
            this.T = null;
            this.S = 2;
            if (c7191qj1.v(this, applicationContext, "service start") == xu) {
                return xu;
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
