package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class TY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TY0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((TY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        TY0 ty0 = new TY0(this.U, interfaceC4174fU);
        ty0.T = obj;
        return ty0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        try {
            if (i == 0) {
                Gg3.i(obj);
                if (AbstractC8011tn2.o((CharSequence) MayaForegroundService.j7.O.getValue())) {
                    Context context = this.U;
                    this.S = 1;
                    Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new C5925m11(context, null), this);
                    if (objH != xu) {
                        objH = ug2;
                    }
                    if (objH == xu) {
                        return xu;
                    }
                }
                return ug2;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        } catch (Throwable unused) {
        }
        return ug2;
    }
}
