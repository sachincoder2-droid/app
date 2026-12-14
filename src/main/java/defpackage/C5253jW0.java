package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: jW0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5253jW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5253jW0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5253jW0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5253jW0 c5253jW0 = new C5253jW0(this.U, interfaceC4174fU);
        c5253jW0.T = obj;
        return c5253jW0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        int i;
        Object obj2;
        Context context;
        String strH;
        Context context2;
        Object objT;
        XU xu = XU.O;
        int i2 = this.S;
        UG2 ug2 = UG2.a;
        char c = 2;
        Context context3 = this.U;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        Gg3.i(obj);
                        objT = obj;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    }
                    return ug2;
                }
                Gg3.i(obj);
                WU wu = (WU) this.T;
                WM0 wm0V = WM0.w.v(context3);
                this.T = wu;
                this.S = 1;
                objT = wm0V.t(this);
                if (objT == xu) {
                    return xu;
                }
                nu1 = (Boolean) objT;
                nu1.getClass();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj3 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj3;
            }
            if (!((Boolean) nu1).booleanValue()) {
                AbstractC3806e6.c("MARKETING calendar alarm ignored: not licensed");
                return ug2;
            }
            int i3 = MarketingAlarmReceiver.a;
            FT ftP = FT.h.p(context3);
            long jCurrentTimeMillis = System.currentTimeMillis();
            List listB = ftP.b();
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : listB) {
                XS xs = (XS) obj4;
                if (xs.n == EnumC8723wT.U) {
                    long j = xs.o;
                    if (j <= 0) {
                        context2 = context3;
                        c = 1;
                    } else if (j > jCurrentTimeMillis) {
                        context2 = context3;
                    } else {
                        context2 = context3;
                        c = xs.s >= j ? (char) 5 : jCurrentTimeMillis - j > 7200000 ? (char) 4 : (char) 3;
                    }
                } else {
                    context2 = context3;
                    c = 1;
                }
                if (c == 3 || c == 4) {
                    arrayList.add(obj4);
                }
                context3 = context2;
                c = 2;
            }
            Context context4 = context3;
            List<XS> listK0 = AbstractC6552oM.k0(arrayList, new C8751wa(28));
            if (listK0.isEmpty()) {
                obj2 = null;
                context = context4;
            } else {
                Iterator it = listK0.iterator();
                while (it.hasNext()) {
                    ftP.i(XS.a((XS) it.next(), 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, jCurrentTimeMillis, null, 786431));
                }
                if (listK0.isEmpty()) {
                    i = 0;
                } else {
                    i = 0;
                    for (XS xs2 : listK0) {
                        if (xs2.n == EnumC8723wT.U) {
                            long j2 = xs2.o;
                            if (j2 > 0 && j2 <= jCurrentTimeMillis && xs2.s < j2 && jCurrentTimeMillis - j2 > 7200000) {
                                i++;
                                if (i < 0) {
                                    AbstractC6820pM.p();
                                    throw null;
                                }
                            }
                        }
                    }
                }
                obj2 = null;
                XS xs3 = (XS) AbstractC6552oM.I(listK0);
                if (listK0.size() == 1 && i == 1) {
                    context = context4;
                    strH = AbstractC8765wc3.h(context, R.string.system_mkt_due_late, new Object[0]);
                } else {
                    context = context4;
                    strH = listK0.size() == 1 ? AbstractC8765wc3.h(context, R.string.system_mkt_due_today, new Object[0]) : AbstractC8765wc3.h(context, R.string.system_mkt_due_many, String.valueOf(listK0.size()));
                }
                String strK = AbstractC1258Mc0.k(xs3.d.P, " ", xs3.c.P.toLowerCase(Locale.ROOT), ": ", xs3.b());
                if (listK0.size() > 1) {
                    strK = AbstractC8765wc3.h(context, R.string.system_mkt_due_more, strK, String.valueOf(listK0.size() - 1));
                }
                String strH2 = AbstractC8765wc3.h(context, R.string.system_mkt_due_body, strK);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("MARKETING due announced: " + listK0.size() + " item(s), " + i + " overdue");
                AbstractC9532zU0.c(90211, context, strH, strH2);
            }
            C3639dU c3639dU = MW0.a;
            this.T = obj2;
            this.S = 2;
            if (MW0.c(context, this) == xu) {
                return xu;
            }
            return ug2;
        } catch (Throwable unused) {
        }
    }
}
