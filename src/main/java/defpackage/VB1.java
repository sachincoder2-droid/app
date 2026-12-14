package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class VB1 {
    public static final Map a;
    public static final LinkedHashMap b;
    public static final List c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final List h;
    public static final Set i;

    static {
        Map mapG = PU0.g(new C5911ly1("maya", B52.i("maya", "maaya", "mayaa")), new C5911ly1("friday", B52.i("friday", "fraide", "fraaide", "fraidey", "fraiday", "fryday", "phraide")), new C5911ly1("venom", B52.i("venom", "venam", "venum", "vinom", "bhenam", "bhenom", "venaam")), new C5911ly1("jarvis", B52.i("jarvis", "jervis", "jarbhis", "jarabhis", "jarvish", "jaarvis")));
        a = mapG;
        LinkedHashMap linkedHashMap = new LinkedHashMap(PU0.f(mapG.size()));
        for (Map.Entry entry : mapG.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            Map map = a;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map.entrySet()) {
                if (!AbstractC2894ag3.b((String) entry2.getKey(), str)) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            linkedHashMap.put(key, AbstractC6552oM.t0(AbstractC7088qM.s(linkedHashMap2.values())));
        }
        b = linkedHashMap;
        c = Collections.singletonList("bula");
        d = B52.i("lao", "laao", "laiye", "lana");
        e = B52.i("switch", "swich", "svich", "suich");
        f = B52.i("aao", "ao", "aaiye", "aaie");
        g = B52.i("baat", "bat");
        h = AbstractC6820pM.i("karao", "karaa", "karwa", "karva", "karai");
        i = B52.i("mat", "matt", "nahi", "nahin", "naheen", "nahee", "nhi", "no", "not", "dont", "never");
    }

    public static boolean a(ArrayList arrayList, int i2) {
        String str = (String) arrayList.get(i2);
        List list = c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC8011tn2.u(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        if (d.contains(str) || e.contains(str)) {
            return true;
        }
        String str2 = (String) AbstractC6552oM.L(i2 + 1, arrayList);
        if (str2 == null) {
            return false;
        }
        if (AbstractC2894ag3.b(str, "le") && f.contains(str2)) {
            return true;
        }
        if (!g.contains(str)) {
            return false;
        }
        List list2 = h;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (AbstractC8011tn2.u(str2, (String) it2.next(), false)) {
                return true;
            }
        }
        return false;
    }
}
