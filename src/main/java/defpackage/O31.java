package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class O31 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ long T;
    public final /* synthetic */ YY1 U;
    public final /* synthetic */ C9140y11 V;
    public final /* synthetic */ Context W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O31(MayaForegroundService mayaForegroundService, long j, YY1 yy1, C9140y11 c9140y11, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mayaForegroundService;
        this.T = j;
        this.U = yy1;
        this.V = c9140y11;
        this.W = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        O31 o31 = (O31) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        o31.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new O31(this.S, this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C7945tZ1 c7945tZ1N = MayaForegroundService.N(this.S);
        C9140y11 c9140y11 = this.V;
        YY1 yy1 = this.U;
        C7409rZ1 c7409rZ1H = c7945tZ1N.h(this.T, new C5283jd(c9140y11, jCurrentTimeMillis, yy1, 4));
        if (yy1.a == 2) {
            C7409rZ1 c7409rZ1 = c9140y11.a;
            if (c7409rZ1.b == EnumC7142qZ1.TASK) {
                if (c7409rZ1H == null) {
                    c7409rZ1H = c7409rZ1;
                }
                String strH = yy1.d;
                if (strH == null) {
                    strH = "";
                }
                boolean zO = AbstractC8011tn2.o(strH);
                Context context = this.W;
                if (zO) {
                    strH = AbstractC8765wc3.h(context, R.string.system_task_failed_unknown, new Object[0]);
                }
                String strH2 = AbstractC8765wc3.h(context, R.string.system_task_failed_text, L83.w(c7409rZ1H), strH);
                L83.u(context, c7409rZ1H.a, AbstractC8765wc3.h(context, R.string.system_task_failed_title, new Object[0]), strH2, false);
            }
        }
        return UG2.a;
    }
}
