package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class Y61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C2942as0 T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y61(C2942as0 c2942as0, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c2942as0;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new Y61(this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C8711wQ c8711wQ;
        C8711wQ c8711wQ2;
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (R03.b(45000L, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        if (this.T.a && ((c8711wQ = this.U.R) == null || !c8711wQ.g())) {
            this.T.a = false;
            if (this.U.j1 && ((c8711wQ2 = this.U.R) == null || !c8711wQ2.g())) {
                this.U.j1 = false;
                this.U.k1 = null;
            }
            AbstractC3806e6.c("SCREEN permission not granted in time — standing down");
        }
        return UG2.a;
    }
}
