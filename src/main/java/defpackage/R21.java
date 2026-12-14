package defpackage;

import android.app.NotificationManager;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class R21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public MayaForegroundService S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ MayaForegroundService V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        R21 r21 = new R21(this.V, interfaceC4174fU);
        r21.U = obj;
        return r21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.U;
            MayaForegroundService mayaForegroundService2 = this.V;
            S72 s72D = S72.g.d(mayaForegroundService2.getApplicationContext());
            this.U = wu;
            this.S = mayaForegroundService2;
            this.T = 1;
            obj = AbstractC7301r83.d(s72D.f, this);
            if (obj == xu) {
                return xu;
            }
            mayaForegroundService = mayaForegroundService2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaForegroundService = this.S;
            Gg3.i(obj);
        }
        ((C4205fb1) obj).getClass();
        mayaForegroundService.d0 = true;
        boolean z = this.V.d0;
        UG2 ug2 = UG2.a;
        if (z && this.V.x2()) {
            this.V.A1(R.string.system_status_standby_short);
            return ug2;
        }
        try {
            ((NotificationManager) this.V.getSystemService("notification")).cancel(7);
        } catch (Throwable unused) {
        }
        this.V.w3("restart not wanted");
        return ug2;
    }
}
