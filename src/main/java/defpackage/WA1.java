package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class WA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ NR1 U;
    public final /* synthetic */ C9185yA1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WA1(NR1 nr1, C9185yA1 c9185yA1, Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nr1;
        this.V = c9185yA1;
        this.W = context;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((WA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new WA1(this.U, this.V, this.W, this.X, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        String strH;
        XU xu = XU.O;
        int i = this.T;
        if (i == 0) {
            Gg3.i(obj);
            String str = this.V.a;
            InterfaceC6123mk1 interfaceC6123mk2 = this.X;
            this.S = interfaceC6123mk2;
            this.T = 1;
            obj = this.U.h(str, 20000L, this);
            if (obj == xu) {
                return xu;
            }
            interfaceC6123mk1 = interfaceC6123mk2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC6123mk1 = this.S;
            Gg3.i(obj);
        }
        AbstractC9398yz1 abstractC9398yz1 = (AbstractC9398yz1) obj;
        boolean z = abstractC9398yz1 instanceof C8594vz1 ? true : abstractC9398yz1 instanceof C8862wz1;
        Context context = this.W;
        if (z) {
            strH = AbstractC8765wc3.h(context, R.string.toolsui_pcwork_job_stop_sent, new Object[0]);
        } else if (abstractC9398yz1 instanceof C8326uz1) {
            strH = AbstractC8765wc3.h(context, R.string.toolsui_pcwork_job_stop_not_running, new Object[0]);
        } else if (AbstractC2894ag3.b(abstractC9398yz1, C9130xz1.b)) {
            strH = AbstractC8765wc3.h(context, R.string.toolsui_pcwork_job_stop_unreachable, new Object[0]);
        } else {
            if (!AbstractC2894ag3.b(abstractC9398yz1, C9130xz1.a)) {
                throw new C6288nN();
            }
            strH = AbstractC8765wc3.h(context, R.string.toolsui_pcwork_job_stop_timeout, new Object[0]);
        }
        interfaceC6123mk1.setValue(strH);
        return UG2.a;
    }
}
