package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: z81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9443z81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9443z81(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9443z81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9443z81 c9443z81 = new C9443z81(this.U, interfaceC4174fU);
        c9443z81.T = obj;
        return c9443z81;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        SD0 sd0;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(5000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        MayaForegroundService mayaForegroundService = this.U;
        C3937eb1 c3937eb1 = mayaForegroundService.P;
        UG2 ug2 = UG2.a;
        if (c3937eb1 == null && (((sd0 = mayaForegroundService.i2) == null || !sd0.c()) && !this.U.e0)) {
            this.U.o2 = false;
            try {
                MayaForegroundService.D3(this.U, false, false, MayaForegroundService.Y5, false, 8);
            } catch (Throwable unused) {
            }
            this.U.A1(MayaForegroundService.Y5);
        }
        return ug2;
    }
}
