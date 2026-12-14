package defpackage;

import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: l51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5677l51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5677l51(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5677l51 c5677l51 = (C5677l51) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5677l51.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5677l51(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean z = this.S.i3 != null;
        this.S.i3 = null;
        this.S.A3 = null;
        File file = AbstractC3806e6.a;
        String str = NR1.e0.j(this.S.getApplicationContext()).O;
        if (str.length() == 0) {
            str = "-";
        }
        AbstractC3806e6.c("CALL over reason=" + ((Object) str) + " started_session=" + this.S.Q);
        C3937eb1 c3937eb1 = this.S.P;
        if (c3937eb1 != null) {
            c3937eb1.n0();
        }
        C3937eb1 c3937eb2 = this.S.P;
        if (c3937eb2 != null) {
            c3937eb2.w0();
        }
        if (this.S.Q) {
            this.S.Q = false;
            MayaForegroundService mayaForegroundService = this.S;
            if (mayaForegroundService.P != null) {
                mayaForegroundService.g2();
            } else if (!mayaForegroundService.e0) {
                this.S.A1(R.string.system_status_standby_short);
            }
        } else {
            MayaForegroundService mayaForegroundService2 = this.S;
            if (mayaForegroundService2.P != null) {
                if (z && !AbstractC8011tn2.n(mayaForegroundService2.h3, this.S.g3)) {
                    MayaForegroundService mayaForegroundService3 = this.S;
                    C3937eb1 c3937eb3 = mayaForegroundService3.P;
                    String str2 = mayaForegroundService3.h3;
                    if (c3937eb3 == null || !c3937eb3.g0() || str2 == null) {
                        MayaForegroundService.z0(this.S, "duet over");
                    } else if (c3937eb3.G0(str2)) {
                        this.S.g3 = str2;
                    }
                }
                this.S.Z3(R.string.system_notif_listening);
            }
        }
        return UG2.a;
    }
}
