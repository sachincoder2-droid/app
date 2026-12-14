package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* JADX INFO: renamed from: m51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5945m51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5945m51(MayaForegroundService mayaForegroundService, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5945m51 c5945m51 = (C5945m51) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5945m51.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5945m51(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        String str = this.T;
        String str2 = this.U;
        GD0 gd0 = MayaForegroundService.T5;
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.getClass();
        try {
            T00 t00 = new T00(mayaForegroundService.getApplicationContext());
            String strConcat = "Research - ".concat(AbstractC5868ln2.p0(60, str));
            P73.i(t00.b(strConcat, "pdf"), MayaForegroundService.h3(strConcat, str2));
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            PU1.f("RESEARCH doc save failed: ", e.getMessage());
        }
        return UG2.a;
    }
}
