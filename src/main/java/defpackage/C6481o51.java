package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: o51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6481o51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6481o51(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C6481o51 c6481o51 = (C6481o51) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c6481o51.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6481o51(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.S;
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        if (c3937eb1 != null) {
            c3937eb1.F0(true);
        }
        mayaForegroundService.P = null;
        MayaForegroundService.G3(mayaForegroundService, true, false, 2);
        return UG2.a;
    }
}
