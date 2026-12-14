package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class Z21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Z21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Z21(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            S72 s72D = S72.g.d(this.T.getApplicationContext());
            this.S = 1;
            obj = AbstractC7301r83.d(s72D.f, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        MayaForegroundService mayaForegroundService = this.T;
        c4205fb1.getClass();
        mayaForegroundService.d0 = true;
        boolean z = c4205fb1.y;
        UG2 ug2 = UG2.a;
        if (z && this.T.x2()) {
            this.T.A1(R.string.system_status_standby_short);
            return ug2;
        }
        this.T.w3("boot standby off");
        return ug2;
    }
}
