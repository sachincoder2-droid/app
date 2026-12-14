package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class N21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        N21 n21 = (N21) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        n21.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        N21 n21 = new N21(this.T, interfaceC4174fU);
        n21.S = obj;
        return n21;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        Gg3.i(obj);
        boolean z = this.T.Y;
        UG2 ug2 = UG2.a;
        if (!z) {
            try {
                MayaForegroundService.D3(this.T, false, true, 0, false, 13);
                nu1 = ug2;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Throwable thA = OU1.a(nu1);
            if (thA != null) {
                File file = AbstractC3806e6.a;
                PU1.f("SERVICE camera foreground promotion failed: ", thA.getMessage());
            }
        }
        return ug2;
    }
}
