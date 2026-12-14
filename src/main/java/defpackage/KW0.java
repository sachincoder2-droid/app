package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class KW0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KW0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        KW0 kw0 = (KW0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        kw0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KW0(this.S, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        char c;
        Gg3.i(obj);
        Context applicationContext = this.S.getApplicationContext();
        long jCurrentTimeMillis = System.currentTimeMillis();
        List listB = FT.h.p(applicationContext).b();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listB) {
            XS xs = (XS) obj2;
            if (xs.n == EnumC8723wT.U) {
                long j = xs.o;
                if (j <= 0) {
                    c = 1;
                } else if (j > jCurrentTimeMillis) {
                    c = 2;
                } else if (xs.s >= j) {
                    c = 5;
                } else {
                    c = jCurrentTimeMillis - j > 7200000 ? (char) 4 : (char) 3;
                }
            } else {
                c = 1;
            }
            if (c == 2 || c == 3 || c == 4) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new Long(((XS) it.next()).o));
        }
        AbstractC0094Ax.d(0, applicationContext, "maya_marketing").putString("calendar_upcoming", AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.j0(arrayList2), 40), ",", null, null, null, 62)).apply();
        List listB2 = C2801aL0.i.k(applicationContext).b();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listB2) {
            JK0 jk0 = (JK0) obj3;
            if (!jk0.k.a() && jk0.p > 0) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new Long(((JK0) it2.next()).p));
        }
        AbstractC0094Ax.d(0, applicationContext, "maya_marketing").putString("followups_upcoming", AbstractC6552oM.Q(AbstractC6552oM.l0(AbstractC6552oM.j0(arrayList4), 120), ",", null, null, null, 62)).apply();
        MW0.a(applicationContext);
        return UG2.a;
    }
}
