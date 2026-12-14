package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C9644zu T;
    public final /* synthetic */ String U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RW0(C9644zu c9644zu, String str, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c9644zu;
        this.U = str;
        this.V = context;
        this.W = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new RW0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            this.S = 1;
            obj = this.T.c(this.U, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C5625ku c5625ku = (C5625ku) obj;
        if (c5625ku == null) {
            Context context = this.V;
            Toast.makeText(context, AbstractC8765wc3.h(context, R.string.toolsui_mkt_limit, "25"), 1).show();
        } else {
            Map map = AbstractC5257jX0.a;
            this.W.setValue(c5625ku);
        }
        return UG2.a;
    }
}
