package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: mW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6057mW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6057mW0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6057mW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C6057mW0 c6057mW0 = new C6057mW0(this.U, interfaceC4174fU);
        c6057mW0.T = obj;
        return c6057mW0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        C5911ly1 c5911ly1C;
        String strH;
        XU xu = XU.O;
        int i = this.S;
        Context context = this.U;
        try {
            if (i == 0) {
                Gg3.i(obj);
                WM0 wm0V = WM0.w.v(context);
                this.S = 1;
                obj = wm0V.t(this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (Boolean) obj;
            nu1.getClass();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        UG2 ug2 = UG2.a;
        if (!zBooleanValue) {
            AbstractC3806e6.c("MARKETING weekly alarm ignored: not licensed");
            return ug2;
        }
        C5625ku c5625kuB = C9644zu.i.n(context).b();
        if (c5625kuB == null || (c5911ly1C = C6533oH0.c(System.currentTimeMillis(), "pichhle hafte")) == null) {
            return ug2;
        }
        ArrayList arrayListA = EH0.i.d(context).a(c5625kuB.a);
        Number number = (Number) c5911ly1C.O;
        long jLongValue = number.longValue();
        Number number2 = (Number) c5911ly1C.P;
        C5911ly1 c5911ly1D = C6533oH0.d(jLongValue, number2.longValue());
        C7604sH0 c7604sH0I = C8140uH0.i(arrayListA, number.longValue(), number2.longValue());
        ArrayList arrayListA2 = C8140uH0.a(c7604sH0I, C8140uH0.i(arrayListA, ((Number) c5911ly1D.O).longValue(), ((Number) c5911ly1D.P).longValue()), BX0.a(context));
        String strA = C6533oH0.a(number.longValue(), number2.longValue());
        Map map = c7604sH0I.c;
        if (map.isEmpty()) {
            strH = AbstractC8765wc3.h(context, R.string.system_mkt_weekly_empty, strA);
        } else {
            String strE = C8140uH0.e((Double) map.get(EnumC8408vH0.LEADS));
            String strD = C8140uH0.d((Double) map.get(EnumC8408vH0.SPEND));
            String strD2 = C8140uH0.d(c7604sH0I.d);
            strH = arrayListA2.isEmpty() ? AbstractC8765wc3.h(context, R.string.system_mkt_weekly_body, strE, strD, strD2) : AbstractC8765wc3.h(context, R.string.system_mkt_weekly_body_alert, strE, strD, strD2, AbstractC5868ln2.p0(120, ((C7069qH0) AbstractC6552oM.I(arrayListA2)).b));
        }
        int i2 = MarketingAlarmReceiver.a;
        AbstractC9532zU0.c(90214, context, AbstractC8765wc3.h(context, R.string.system_mkt_weekly_title, AbstractC5868ln2.p0(30, c5625kuB.b)), strH);
        return ug2;
    }
}
