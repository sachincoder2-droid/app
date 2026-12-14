package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class W61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C5109iz U;
    public final /* synthetic */ MayaForegroundService V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W61(int i, C5109iz c5109iz, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = c5109iz;
        this.V = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((W61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new W61(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        int i2 = this.T;
        long j = i2 > 0 ? ((long) i2) * 1000 : 600000L;
        this.S = 1;
        if (R03.b(j, this) == xu) {
            return xu;
        }
        if (this.U.l != null) {
            this.S = 2;
            if (MayaForegroundService.F0(this.V, this) == xu) {
                return xu;
            }
        }
        return UG2.a;
    }
}
