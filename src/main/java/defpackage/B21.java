package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class B21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ long T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B21(long j, InterfaceC4174fU interfaceC4174fU, MayaForegroundService mayaForegroundService) {
        super(2, interfaceC4174fU);
        this.T = j;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((B21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new B21(this.T, interfaceC4174fU, this.U);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            long j = this.T;
            this.S = 1;
            if (R03.b(j, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean z = this.U.o2;
        UG2 ug2 = UG2.a;
        if (!z && !this.U.e0) {
            MayaForegroundService mayaForegroundService = this.U;
            if (mayaForegroundService.P == null) {
                if (!mayaForegroundService.J2) {
                    AbstractC3806e6.c("LIVE reconnect parked reason=no-network (lease)");
                    this.U.S2();
                    return ug2;
                }
                MayaForegroundService.G3(this.U, true, false, 2);
            }
        }
        return ug2;
    }
}
