package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class J31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J31(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((J31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new J31(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        boolean z = this.S.o2;
        UG2 ug2 = UG2.a;
        if (!z) {
            MayaForegroundService mayaForegroundService = this.S;
            if (mayaForegroundService.P == null && !mayaForegroundService.K3()) {
                this.S.A1(MayaForegroundService.Y5);
                C2544Yl2 c2544Yl2 = MayaForegroundService.h6;
                EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.S;
                c2544Yl2.getClass();
                c2544Yl2.j(null, enumC5004ia1);
            }
        }
        return ug2;
    }
}
