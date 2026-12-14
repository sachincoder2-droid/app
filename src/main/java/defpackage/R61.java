package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class R61 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C3937eb1 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R61(MayaForegroundService mayaForegroundService, C3937eb1 c3937eb1, String str, Context context, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = mayaForegroundService;
        this.U = c3937eb1;
        this.V = str;
        this.W = context;
        this.X = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((R61) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new R61(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        C3937eb1 c3937eb1 = this.U;
        MayaForegroundService mayaForegroundService = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            AbstractC3806e6.c("GIFT line said");
            C3937eb1.z0(c3937eb1, this.V, false, false, 6);
            return ug2;
        }
        Gg3.i(obj);
        Q61 q61 = new Q61(null, c3937eb1, mayaForegroundService);
        this.S = 1;
        obj = AbstractC6885pb3.q(1200000L, q61, this);
        if (obj == xu) {
            return xu;
        }
        Boolean bool = (Boolean) obj;
        if ((bool != null ? bool.booleanValue() : false) && mayaForegroundService.P == c3937eb1) {
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            P61 p61 = new P61(this.W, this.X, null);
            this.S = 2;
            if (AbstractC5030if3.h(executorC8203uX, p61, this) == xu) {
                return xu;
            }
            AbstractC3806e6.c("GIFT line said");
            C3937eb1.z0(c3937eb1, this.V, false, false, 6);
        }
        return ug2;
    }
}
