package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class X31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X31(MayaForegroundService mayaForegroundService, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((X31) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        X31 x31 = new X31(this.U, this.V, interfaceC4174fU);
        x31.T = obj;
        return x31;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        MayaForegroundService mayaForegroundService = this.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    Gg3.i(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
            }
            Gg3.i(obj);
            C5930m21 c5930m21 = mayaForegroundService.z5;
            this.S = 1;
            obj = c5930m21.b(this);
            if (obj == xu) {
                return xu;
            }
            nu1 = (String) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str == null) {
            return ug2;
        }
        AX ax = AbstractC5651l00.a;
        W31 w31 = new W31(str, this.V, mayaForegroundService, null);
        this.S = 2;
        return AbstractC5030if3.h(ax, w31, this) == xu ? xu : ug2;
    }
}
