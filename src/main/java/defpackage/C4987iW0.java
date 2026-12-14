package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: iW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4987iW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4987iW0(Context context, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4987iW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4987iW0 c4987iW0 = new C4987iW0(this.U, this.V, interfaceC4174fU);
        c4987iW0.T = obj;
        return c4987iW0;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        UG2 ug2 = UG2.a;
        Context context = this.U;
        try {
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
                    return ug2;
                }
                Gg3.i(obj);
                WU wu = (WU) this.T;
                WM0 wm0V = WM0.w.v(context);
                this.T = wu;
                this.S = 1;
                obj = wm0V.t(this);
                if (obj == xu) {
                    return xu;
                }
                nu1 = (Boolean) obj;
                nu1.getClass();
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            AbstractC3806e6.c("MARKETING follow-up alarm ignored: not licensed");
            return ug2;
        }
        List listB = C2801aL0.i.k(context).b();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : listB) {
            JK0 jk0 = (JK0) obj3;
            if (!jk0.k.a()) {
                long j = jk0.p;
                if (1 <= j && j <= this.V) {
                    arrayList.add(obj3);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("MARKETING follow-ups due: " + arrayList.size());
            int i2 = MarketingAlarmReceiver.a;
            AbstractC9532zU0.c(90213, context, AbstractC8765wc3.g(context, R.plurals.system_mkt_followups_title, arrayList.size(), String.valueOf(arrayList.size())), AbstractC8765wc3.h(context, R.string.system_mkt_followups_body, AbstractC3708dj.j(AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 3), ", ", null, null, C3640dU0.c0, 30), arrayList.size() > 3 ? AbstractC6494o8.j(" +", arrayList.size() - 3) : "")));
        }
        C3639dU c3639dU = MW0.a;
        this.T = null;
        this.S = 2;
        if (MW0.c(context, this) == xu) {
            return xu;
        }
        return ug2;
    }
}
