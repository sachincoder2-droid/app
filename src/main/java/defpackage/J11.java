package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class J11 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public MayaForegroundService S;
    public int T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J11(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((J11) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new J11(this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            MayaForegroundService mayaForegroundService2 = this.U;
            S72 s72D = S72.g.d(mayaForegroundService2.getApplicationContext());
            this.S = mayaForegroundService2;
            this.T = 1;
            Object objD = AbstractC7301r83.d(s72D.f, this);
            if (objD == xu) {
                return xu;
            }
            mayaForegroundService = mayaForegroundService2;
            obj = objD;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mayaForegroundService = this.S;
            Gg3.i(obj);
        }
        ((C4205fb1) obj).getClass();
        mayaForegroundService.d0 = true;
        if (this.U.d0) {
            MayaForegroundService mayaForegroundService3 = this.U;
            if (mayaForegroundService3.P == null && !mayaForegroundService3.e0) {
                this.U.A1(R.string.system_status_standby_short);
            }
        } else if (this.U.e0) {
            MayaForegroundService mayaForegroundService4 = this.U;
            C2020Tk2 c2020Tk2 = mayaForegroundService4.k0;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            mayaForegroundService4.k0 = null;
            C2020Tk2 c2020Tk3 = this.U.l0;
            if (c2020Tk3 != null) {
                c2020Tk3.g(null);
            }
            C2020Tk2 c2020Tk4 = this.U.i0;
            if (c2020Tk4 != null) {
                c2020Tk4.g(null);
            }
            DQ2 dq2 = this.U.g0;
            if (dq2 != null) {
                dq2.d();
            }
            MayaForegroundService mayaForegroundService5 = this.U;
            mayaForegroundService5.g0 = null;
            mayaForegroundService5.e0 = false;
            C2544Yl2 c2544Yl2 = MayaForegroundService.X6;
            Boolean bool = Boolean.FALSE;
            c2544Yl2.getClass();
            c2544Yl2.j(null, bool);
            C2544Yl2 c2544Yl3 = MayaForegroundService.h6;
            EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.O;
            c2544Yl3.getClass();
            c2544Yl3.j(null, enumC5004ia1);
            MayaForegroundService mayaForegroundService6 = this.U;
            if (mayaForegroundService6.P == null) {
                mayaForegroundService6.w3("wake pref off");
            }
        }
        return UG2.a;
    }
}
