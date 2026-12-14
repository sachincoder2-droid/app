package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: p71, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6759p71 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6759p71(MayaForegroundService mayaForegroundService, int i, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6759p71) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6759p71(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        MayaForegroundService mayaForegroundService = this.S;
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        UG2 ug2 = UG2.a;
        if (c3937eb1 == null && !mayaForegroundService.K3() && !this.S.e0) {
            this.S.o2 = false;
            this.S.A1(this.T);
        }
        return ug2;
    }
}
