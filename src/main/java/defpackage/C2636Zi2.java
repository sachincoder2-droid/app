package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Zi2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2636Zi2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ C6887pc0 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ C2628Zg2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2636Zi2(List list, Context context, C6887pc0 c6887pc0, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, C2628Zg2 c2628Zg2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = list;
        this.U = context;
        this.V = c6887pc0;
        this.W = interfaceC6123mk1;
        this.X = c3639dU;
        this.Y = c2628Zg2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2636Zi2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2636Zi2(this.T, this.U, this.V, this.W, (C3639dU) this.X, this.Y, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        C6887pc0 c6887pc0 = this.V;
        List list = this.T;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2532Yi2 c2532Yi2 = new C2532Yi2(c6887pc0, list, null);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c2532Yi2, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        int size = list.size();
        Context context = this.U;
        this.W.setValue(iIntValue == size ? AbstractC8765wc3.g(context, R.plurals.settings_safety_sos_bulk_added, iIntValue, String.valueOf(iIntValue)) : AbstractC8765wc3.h(context, R.string.settings_safety_sos_bulk_partial, String.valueOf(iIntValue), String.valueOf(list.size() - iIntValue)));
        AbstractC4321g13.g(this.X, this.Y, c6887pc0);
        return UG2.a;
    }
}
