package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: zA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9453zA1 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashSet b = new LinkedHashSet();

    public final boolean a(TD0 td0, String str, String str2, long j) {
        C9185yA1 c9185yA1;
        C9185yA1 c9185yA2;
        IA1 ia1E = Pa3.e(td0.b);
        if (ia1E != null && !ia1E.P) {
            String str3 = td0.a;
            if (!AbstractC8011tn2.o(str3)) {
                LinkedHashMap linkedHashMap = this.a;
                C9185yA1 c9185yA3 = (C9185yA1) linkedHashMap.get(str3);
                if (c9185yA3 != null) {
                    IA1 ia1 = c9185yA3.c;
                    if (!ia1.P && ia1 != IA1.V && ia1 != IA1.W) {
                        return false;
                    }
                }
                String str4 = td0.a;
                if (c9185yA3 == null) {
                    c9185yA1 = new C9185yA1(str4, AbstractC5868ln2.p0(200, str), ia1E, 0, null, j, j, null, null, null, 32664);
                    c9185yA2 = c9185yA3;
                } else {
                    c9185yA1 = c9185yA3;
                    c9185yA2 = c9185yA1;
                }
                linkedHashMap.put(str4, C9185yA1.a(c9185yA1, null, ia1E, Math.max(c9185yA2 != null ? c9185yA2.d : 0, td0.c), null, j, j, AbstractC5868ln2.p0(4000, str2), 0.0d, true, null, false, null, null, 27187));
                return true;
            }
        }
        return false;
    }

    public final boolean b(TD0 td0, String str, String str2, long j) {
        String str3 = td0.a;
        if (AbstractC8011tn2.o(str3)) {
            return false;
        }
        LinkedHashMap linkedHashMap = this.a;
        C9185yA1 c9185yA1 = (C9185yA1) linkedHashMap.get(str3);
        int i = td0.c;
        if (c9185yA1 == null) {
            String strP0 = AbstractC5868ln2.p0(200, str);
            IA1 ia1 = IA1.Q;
            int i2 = i < 0 ? 0 : i;
            String strP1 = AbstractC5868ln2.p0(4000, str2);
            String strI = C9550zY2.i(str);
            String str4 = td0.a;
            linkedHashMap.put(str4, new C9185yA1(str4, strP0, ia1, i2, null, j, j, strP1, null, strI, 24208));
            return true;
        }
        if (!c9185yA1.c.P) {
            return false;
        }
        String strP2 = c9185yA1.b;
        if (AbstractC8011tn2.o(strP2)) {
            strP2 = AbstractC5868ln2.p0(200, str);
        }
        int iMax = Math.max(c9185yA1.d, i);
        String strP3 = AbstractC5868ln2.p0(4000, str2);
        if (AbstractC8011tn2.o(strP3)) {
            strP3 = c9185yA1.i;
        }
        String str5 = strP3;
        String str6 = c9185yA1.n;
        linkedHashMap.put(str3, C9185yA1.a(c9185yA1, strP2, null, iMax, null, j, 0L, str5, 0.0d, false, null, false, AbstractC8011tn2.o(str6) ? C9550zY2.i(str) : str6, null, 24245));
        return true;
    }

    public final boolean c(long j) {
        LinkedHashMap linkedHashMap = this.a;
        boolean z = false;
        for (Map.Entry entry : AbstractC6552oM.q0(linkedHashMap.entrySet())) {
            String str = (String) entry.getKey();
            C9185yA1 c9185yA1 = (C9185yA1) entry.getValue();
            if (!c9185yA1.c.P || j - c9185yA1.g <= 172800000) {
                linkedHashMap = linkedHashMap;
            } else {
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                linkedHashMap2.put(str, C9185yA1.a(c9185yA1, null, IA1.V, 0, null, 0L, j, null, 0.0d, true, null, false, null, null, 31611));
                linkedHashMap = linkedHashMap2;
                z = true;
            }
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        Collection collectionValues = linkedHashMap3.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            C9185yA1 c9185yA2 = (C9185yA1) obj;
            if (!c9185yA2.c.P && j - Math.max(c9185yA2.h, c9185yA2.g) > 259200000) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C9185yA1) it.next()).a);
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            linkedHashMap3.remove((String) it2.next());
        }
        boolean z2 = z || (arrayList2.isEmpty() ^ true);
        Collection collectionValues2 = linkedHashMap3.values();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : collectionValues2) {
            if (!((C9185yA1) obj2).c.P) {
                arrayList3.add(obj2);
            }
        }
        List listK0 = AbstractC6552oM.k0(arrayList3, new C9086xo1(5));
        int size = linkedHashMap3.size() - 40;
        if (size <= 0) {
            return z2;
        }
        Iterator it3 = AbstractC6552oM.l0(listK0, size).iterator();
        while (it3.hasNext()) {
            linkedHashMap3.remove(((C9185yA1) it3.next()).a);
        }
        return true;
    }

    public final boolean d(String str) {
        LinkedHashMap linkedHashMap = this.a;
        C9185yA1 c9185yA1 = (C9185yA1) linkedHashMap.get(str);
        if (c9185yA1 == null) {
            return false;
        }
        if (c9185yA1.c != IA1.Q) {
            return false;
        }
        linkedHashMap.put(str, C9185yA1.a(c9185yA1, null, IA1.R, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, null, 32763));
        return true;
    }
}
