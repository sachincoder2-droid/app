package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class G61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G61(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        G61 g61 = (G61) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        g61.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new G61(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.S;
        C2020Tk2 c2020Tk2 = mayaForegroundService.l4;
        if (c2020Tk2 == null || !c2020Tk2.c()) {
            mayaForegroundService.l4 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new P21(mayaForegroundService, null), 3);
        }
        return UG2.a;
    }
}
