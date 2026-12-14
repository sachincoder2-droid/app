package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BQ2 {
    public static final List a = AbstractC6820pM.i("utha", "uthna", "uthne", "uthao", "uthaa", "jaga", "jagana", "jagaa", "jagao", "wake", "neend", "subah", "morning", "so raha", "so jaun", "sone ja", "good night");

    public static boolean a(int i, String str, ArrayList arrayList) {
        if (c(str)) {
            return true;
        }
        ArrayList arrayListG = AbstractC6552oM.G(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListG) {
            if (!AbstractC8011tn2.o((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            return 3 <= i && i < 11;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (c((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static C9250yQ2 b(List list, List list2, long j, ZoneId zoneId) {
        LocalDate localDate = Instant.ofEpochMilli(j).atZone(zoneId).toLocalDate();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            long j2 = ((C9518zQ2) obj).a;
            if (j2 >= j - 60000 && AbstractC2894ag3.b(Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate(), localDate)) {
                arrayList.add(obj);
            }
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList, new O92(23)), 6);
        LocalDate localDateMinusDays = localDate.minusDays(1L);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            AQ2 aq2 = (AQ2) obj2;
            if (aq2.a && (!AbstractC8011tn2.o(aq2.b)) && AbstractC2894ag3.b(Instant.ofEpochMilli(aq2.c).atZone(zoneId).toLocalDate(), localDateMinusDays)) {
                arrayList2.add(obj2);
            }
        }
        List listK0 = AbstractC6552oM.k0(arrayList2, new O92(24));
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listK0, 10));
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            arrayList3.add(AbstractC5868ln2.p0(140, AbstractC5868ln2.s0(((AQ2) it.next()).b.replace('\n', ' ')).toString()));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (((String) obj3).length() >= 6) {
                arrayList4.add(obj3);
            }
        }
        return new C9250yQ2(listL0, AbstractC6552oM.m0(6, arrayList4));
    }

    public static boolean c(String str) {
        if (AbstractC8011tn2.o(str)) {
            return false;
        }
        String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }
}
