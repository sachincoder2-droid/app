package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: j61, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5146j61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5146j61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C5146j61 c5146j61 = (C5146j61) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c5146j61.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5146j61(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        try {
            MayaForegroundService mayaForegroundService = this.S;
            mayaForegroundService.h0 = C7374rQ2.a.b(mayaForegroundService.getApplicationContext());
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
