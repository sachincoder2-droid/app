package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class SG2 {
    public static final List a = AbstractC6820pM.i("hata", "nikal", "nikaal", "mita", "dele", "deli", "dile", "dili", "remov", "rimuv", "uninst", "aninst", "unist", "uninstal");
    public static final List b = AbstractC6820pM.i("ninst", "nainst");

    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:1: B:28:0x0055->B:53:?, LOOP_END, SYNTHETIC] */
    public static boolean a(ArrayList arrayList, List list) {
        List list2;
        Iterator it;
        if (arrayList.isEmpty()) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                List list3 = a;
                if ((list3 instanceof Collection) && list3.isEmpty()) {
                    list2 = b;
                    if (list2 instanceof Collection) {
                    }
                    it = list2.iterator();
                    while (it.hasNext()) {
                        if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                        }
                    }
                } else {
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC8011tn2.u(str, (String) it3.next(), false)) {
                        }
                    }
                    list2 = b;
                    if ((list2 instanceof Collection) || !list2.isEmpty()) {
                        it = list2.iterator();
                        while (it.hasNext()) {
                            if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                            }
                        }
                    }
                }
                return true;
            }
        }
        if (list.isEmpty()) {
            return false;
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            String str2 = (String) it4.next();
            if ((!AbstractC8011tn2.o(str2)) && AbstractC6392nk2.h(str2, arrayList)) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList b(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
