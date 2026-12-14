package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class C51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ Long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51(MayaForegroundService mayaForegroundService, Long l, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = l;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C51(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jF;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.T.j0++;
            if (this.U != null) {
                this.T.j0 = 0;
                jF = this.U.longValue();
            } else if (this.T.j0 > 12) {
                this.T.j0 = 0;
                jF = 30000;
            } else {
                jF = AbstractC9316yf3.f(((long) this.T.j0) * 800, 5000L);
            }
            this.S = 1;
            if (R03.b(jF, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean z = this.T.e0;
        UG2 ug2 = UG2.a;
        if (!z) {
            return ug2;
        }
        DQ2 dq2 = this.T.g0;
        if (dq2 != null) {
            dq2.d();
        }
        MayaForegroundService mayaForegroundService = this.T;
        mayaForegroundService.g0 = null;
        mayaForegroundService.J3();
        return ug2;
    }
}
