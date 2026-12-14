package defpackage;

import android.content.Context;
import android.os.Build;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: c21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3253c21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C8336v11 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3253c21(MayaForegroundService mayaForegroundService, boolean z, C8336v11 c8336v11, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = z;
        this.U = c8336v11;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C3253c21 c3253c21 = (C3253c21) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c3253c21.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3253c21(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.S;
        boolean z = this.T;
        C8336v11 c8336v11 = this.U;
        boolean z2 = mayaForegroundService.y4;
        mayaForegroundService.y4 = z;
        if (z) {
            int i = c8336v11.a;
            Integer num = c8336v11.b;
            boolean z3 = true;
            if (num == null ? i <= 1 : num.intValue() <= 0) {
                z3 = false;
            }
            mayaForegroundService.J5 = z3;
            C3626dQ2 c3626dQ2 = C3626dQ2.a;
            Context applicationContext = mayaForegroundService.getApplicationContext();
            if (z3) {
                c3626dQ2.h(applicationContext, false, QL2.V);
            } else {
                c3626dQ2.h(applicationContext, false, QL2.Y);
            }
            if (!z2) {
                File file = AbstractC3806e6.a;
                String str = z3 ? "another app is recording" : "a silenced recorder (no microphone type in the background, or the mic privacy switch)";
                int i2 = c8336v11.a;
                boolean z4 = mayaForegroundService.K5;
                int i3 = Build.VERSION.SDK_INT;
                Object obj2 = c8336v11.b;
                if (obj2 == null) {
                    obj2 = "?";
                }
                boolean z5 = mayaForegroundService.F5;
                StringBuilder sbL = AbstractC1329Mu.l("WAKE listener hears only digital silence for 5 min: ", i2, str, " recordings=", " inForeground=");
                sbL.append(z4);
                sbL.append(" sdk=");
                sbL.append(i3);
                sbL.append(" unsilenced=");
                sbL.append(obj2);
                sbL.append(" micType=");
                sbL.append(z5);
                AbstractC3806e6.c(sbL.toString());
            }
        } else {
            mayaForegroundService.J5 = false;
            if (z2) {
                AbstractC3806e6.c("WAKE listener hears sound again after a silenced stretch");
            }
        }
        mayaForegroundService.d3();
        return UG2.a;
    }
}
