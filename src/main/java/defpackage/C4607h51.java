package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: h51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4607h51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4607h51(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4607h51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4607h51(this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        BW0 bw0;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(6000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
        C3004b6 c3004b6 = (C3004b6) c2544Yl2.getValue();
        if (c3004b6 != null && (str = c3004b6.a) != null && AbstractC8011tn2.u(str, "Marketing", false) && ((bw0 = this.T.Q1) == null || !bw0.j())) {
            c2544Yl2.i(null);
        }
        return UG2.a;
    }
}
