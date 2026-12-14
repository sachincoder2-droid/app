package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: vN0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8432vN0 {
    public static final Set a = B52.i(1, 3, 5);

    public static ArrayList a(long j, ArrayList arrayList) {
        long j2 = j - 5184000000L;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8164uN0 c8164uN0 = (C8164uN0) it.next();
            long j3 = c8164uN0.c;
            if (j3 >= j2 && j3 <= j) {
                if (a.contains(Integer.valueOf(c8164uN0.b))) {
                    StringBuilder sb = new StringBuilder();
                    String str = c8164uN0.a;
                    int length = str.length();
                    for (int i = 0; i < length; i++) {
                        char cCharAt = str.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                    }
                    String strQ0 = AbstractC5868ln2.q0(10, sb.toString());
                    if (strQ0.length() >= 6) {
                        Integer num = (Integer) map.get(strQ0);
                        if (num == null) {
                            num = 0;
                        }
                        map.put(strQ0, Integer.valueOf(num.intValue() + 1));
                        C8164uN0 c8164uN1 = (C8164uN0) map2.get(strQ0);
                        if ((c8164uN1 != null ? c8164uN1.c : Long.MIN_VALUE) < c8164uN0.c) {
                            map2.put(strQ0, c8164uN0);
                        }
                    }
                }
            }
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(map.keySet(), new C1074Ki(new G30(map, 2), map2)), 12);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it2 = listL0.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C8164uN0) map2.get((String) it2.next())).a);
        }
        return arrayList2;
    }
}
