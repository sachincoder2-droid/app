package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: w21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8609w21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8609w21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8609w21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8609w21(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        int i;
        XU xu = XU.O;
        int i2 = this.S;
        if (i2 == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(6000L, this) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C3004b6 c3004b6 = (C3004b6) MayaForegroundService.T6.getValue();
        if (c3004b6 != null && ((i = c3004b6.c) == 4 || i == 5 || i == 6)) {
            this.T.getClass();
            MayaForegroundService.O1();
        }
        return UG2.a;
    }
}
