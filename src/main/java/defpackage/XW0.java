package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.getmaya.android.R;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class XW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ AbstractC0762Hi W;
    public final /* synthetic */ String X;
    public final /* synthetic */ InterfaceC6123mk1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XW0(Context context, C7081qK0 c7081qK0, AbstractC0762Hi abstractC0762Hi, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = c7081qK0;
        this.W = abstractC0762Hi;
        this.X = str;
        this.Y = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((XW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        AbstractC0762Hi abstractC0762Hi = this.W;
        XW0 xw0 = new XW0(this.U, (C7081qK0) this.V, abstractC0762Hi, this.X, this.Y, interfaceC4174fU);
        xw0.T = obj;
        return xw0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                AbstractC0762Hi abstractC0762Hi = this.W;
                String str = this.X;
                XS xs = ((C8187uT) abstractC0762Hi).b;
                this.S = 1;
                obj = AbstractC5030if3.h(AbstractC5651l00.a, new C5508kT(xs, context, str, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (XS) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        XS xs2 = (XS) (nu1 instanceof NU1 ? null : nu1);
        if (xs2 == null) {
            String strH = AbstractC8765wc3.h(context, R.string.toolsui_mkt_no_picture, new Object[0]);
            Map map = AbstractC5257jX0.a;
            Toast.makeText(context, strH, 0).show();
        } else {
            this.V.k(xs2);
        }
        Map map2 = AbstractC5257jX0.a;
        this.Y.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
