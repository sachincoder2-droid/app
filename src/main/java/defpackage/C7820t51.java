package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: t51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7820t51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C8770wd3 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7820t51(InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService, String str) {
        super(2, interfaceC4174fU);
        C8770wd3 c8770wd3 = C8770wd3.b0;
        this.S = mayaForegroundService;
        this.T = str;
        this.U = c8770wd3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7820t51 c7820t51 = (C7820t51) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c7820t51.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7820t51(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.S;
        String str = this.T;
        this.U.getClass();
        String str2 = C8770wd3.f0;
        GD0 gd0 = MayaForegroundService.T5;
        mayaForegroundService.getClass();
        try {
            AbstractC3946ed0.q(new T00(mayaForegroundService.getApplicationContext()).b("Script - ".concat(AbstractC5868ln2.p0(60, str)), "txt"), str + "\n\n" + str2);
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            PU1.f("SCRIPT doc save failed: ", e.getMessage());
        }
        return UG2.a;
    }
}
