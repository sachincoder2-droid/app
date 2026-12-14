package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q41(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Q41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Q41 q41 = new Q41(this.U, interfaceC4174fU);
        q41.T = obj;
        return q41;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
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
                return UG2.a;
            }
            Gg3.i(obj);
            this.T = (WU) this.T;
            this.S = 1;
            if (R03.b(90000L, this) == xu) {
                return xu;
            }
            MayaForegroundService mayaForegroundService = this.U;
            ArrayList arrayListB = V70.b.r(mayaForegroundService.getApplicationContext()).b();
            C0673Gl2 c0673Gl2 = C0673Gl2.a;
            Context applicationContext = mayaForegroundService.getApplicationContext();
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListB.iterator();
            while (it.hasNext()) {
                AbstractC8159uM.u(U63.d(new C8479vZ((D70) it.next(), "", -1, 8)), arrayList);
            }
            List listC = AbstractC6552oM.C(arrayList);
            this.T = null;
            this.S = 2;
            if (c0673Gl2.h(applicationContext, listC, this) == xu) {
                return xu;
            }
        } catch (Throwable unused) {
        }
        return UG2.a;
    }
}
