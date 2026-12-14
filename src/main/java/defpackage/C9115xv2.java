package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.tapsend.TapShareActivity;
import java.util.List;

/* JADX INFO: renamed from: xv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9115xv2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ TapShareActivity U;
    public final /* synthetic */ List V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9115xv2(Context context, TapShareActivity tapShareActivity, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = tapShareActivity;
        this.V = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9115xv2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9115xv2(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        TapShareActivity tapShareActivity = this.U;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C8847wv2 c8847wv2 = new C8847wv2(tapShareActivity, this.V, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c8847wv2, this);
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
        boolean z = abstractC5218jN1 instanceof C4684hN1;
        Context context = this.T;
        if (z) {
            Toast.makeText(context, AbstractC8765wc3.h(context, R.string.system_tapsend_quick_share_failed, new Object[0]), 1).show();
        } else {
            if (AbstractC2894ag3.b(abstractC5218jN1, C4416gN1.a)) {
                Toast.makeText(context, AbstractC8765wc3.h(context, R.string.system_tapsend_quick_share_missing, new Object[0]), 1).show();
            }
            tapShareActivity.finish();
        }
        return UG2.a;
    }
}
