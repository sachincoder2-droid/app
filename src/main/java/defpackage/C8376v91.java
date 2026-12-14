package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: v91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8376v91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ C5286jd2 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8376v91(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = c5286jd2;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8376v91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8376v91(this.T, this.U, this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws Throwable {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.U.a;
            this.S = 1;
            obj = this.T.y(str, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Context context = this.V;
        AbstractC6190n03.h(context, zBooleanValue ? AbstractC8765wc3.h(context, R.string.toolsui_home_blinking, new Object[0]) : AbstractC8765wc3.h(context, R.string.toolsui_home_not_reachable, new Object[0]));
        return UG2.a;
    }
}
