package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Bw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0197Bw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ QO0 S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0197Bw2(InterfaceC4174fU interfaceC4174fU, QO0 qo0, Context context) {
        super(2, interfaceC4174fU);
        this.S = qo0;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C0197Bw2 c0197Bw2 = (C0197Bw2) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        c0197Bw2.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0197Bw2(interfaceC4174fU, this.S, this.T);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Long lValueOf;
        Gg3.i(obj);
        List list = (List) C0509Ew2.c.getValue();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((QO0) it.next()).a);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((QO0) it.next()).a);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : Long.MIN_VALUE;
        QO0 qo0 = this.S;
        QO0 qo0A = QO0.a(qo0, Math.max(qo0.i, jLongValue + 1), null, 0, 4094);
        List<C6172mw2> listD = qo0A.j;
        int size = listD.size();
        int size2 = qo0A.l;
        if (size > 4000) {
            size2 += listD.size() - 4000;
            listD = AbstractC6552oM.m0(4000, listD);
        }
        int size3 = 0;
        for (C6172mw2 c6172mw2 : listD) {
            size3 += (c6172mw2.b.size() * 16) + c6172mw2.a.length() + 24;
        }
        int i = 0;
        while (size3 > 800000 && i < listD.size() - 1) {
            size3 -= ((((C6172mw2) listD.get(i)).b.size() * 16) + ((C6172mw2) listD.get(i)).a.length()) + 24;
            i++;
        }
        if (i > 0) {
            size2 += i;
            listD = AbstractC6552oM.D(listD, i);
        }
        ArrayList arrayList = new ArrayList(AbstractC6552oM.m0(20, AbstractC6552oM.d0(QO0.a(qo0A, 0L, listD, size2, 1535), list)));
        while (arrayList.size() > 1) {
            Iterator it2 = arrayList.iterator();
            int length = 0;
            while (it2.hasNext()) {
                length += Qh3.k((QO0) it2.next()).toString().length();
            }
            if (length <= 5242880) {
                break;
            }
            arrayList.remove(0);
        }
        boolean z = C0509Ew2.f;
        boolean zIsEmpty = arrayList.isEmpty();
        if ((!z || !zIsEmpty) && Bb3.o(new File(this.T.getApplicationContext().getFilesDir(), "terminal/history.json"), Qh3.j(arrayList))) {
            C0509Ew2.f = false;
        }
        C2544Yl2 c2544Yl2 = C0509Ew2.c;
        c2544Yl2.getClass();
        c2544Yl2.j(null, arrayList);
        return UG2.a;
    }
}
