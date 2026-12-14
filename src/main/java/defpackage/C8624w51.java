package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: w51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8624w51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ long U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8624w51(MayaForegroundService mayaForegroundService, long j, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = j;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8624w51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8624w51(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            if (MayaForegroundService.h0(this.T, this.U, this.V, this) == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        return UG2.a;
    }
}
