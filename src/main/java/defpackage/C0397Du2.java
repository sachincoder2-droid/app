package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.tapsend.TapSendActivity;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Du2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0397Du2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ TapSendActivity T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0397Du2(InterfaceC4174fU interfaceC4174fU, Context context, TapSendActivity tapSendActivity, List list) {
        super(2, interfaceC4174fU);
        this.T = tapSendActivity;
        this.U = context;
        this.V = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0397Du2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0397Du2(interfaceC4174fU, this.U, this.T, this.V);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        TapSendActivity tapSendActivity = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0293Cu2 c0293Cu2 = new C0293Cu2(null, this.U, tapSendActivity, this.V);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c0293Cu2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        AbstractC5218jN1 abstractC5218jN1 = (AbstractC5218jN1) obj;
        if (abstractC5218jN1 instanceof C4684hN1) {
            Set set = TapSendActivity.n0;
            Toast.makeText(tapSendActivity.getApplicationContext(), AbstractC8765wc3.h(tapSendActivity, R.string.system_tapsend_quick_share_failed, new Object[0]), 1).show();
        } else {
            if (AbstractC2894ag3.b(abstractC5218jN1, C4416gN1.a)) {
                Set set2 = TapSendActivity.n0;
                Toast.makeText(tapSendActivity.getApplicationContext(), AbstractC8765wc3.h(tapSendActivity, R.string.system_tapsend_quick_share_missing, new Object[0]), 1).show();
            }
            tapSendActivity.l0 = true;
            if (!((AbstractC6168mv2) tapSendActivity.l().c.O.getValue()).c()) {
                C1852Ru2 c1852Ru2L = tapSendActivity.l();
                C1228Lu2 c1228Lu2 = c1852Ru2L.f;
                if (c1228Lu2 != null) {
                    c1228Lu2.k = true;
                }
                c1852Ru2L.d(C2060Tu2.b);
                if (c1228Lu2 != null) {
                    C1852Ru2.j(c1228Lu2);
                }
            }
            tapSendActivity.l().g();
            tapSendActivity.finish();
        }
        return UG2.a;
    }
}
