package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q30 {
    public static final Map a = PU0.g(new C5911ly1("Sulafat", 261), new C5911ly1("Autonoe", 253), new C5911ly1("Leda", 245), new C5911ly1("Zephyr", 233), new C5911ly1("Kore", 231), new C5911ly1("Aoede", 226), new C5911ly1("Vindemiatrix", 226), new C5911ly1("Despina", 224), new C5911ly1("Laomedeia", 212), new C5911ly1("Erinome", 205), new C5911ly1("Callirrhoe", 197), new C5911ly1("Gacrux", 168), new C5911ly1("Pulcherrima", 161), new C5911ly1("Achernar", 156), new C5911ly1("Fenrir", 137), new C5911ly1("Rasalgethi", 129), new C5911ly1("Orus", 128), new C5911ly1("Alnilam", 118), new C5911ly1("Puck", 117), new C5911ly1("Achird", 107), new C5911ly1("Sadachbia", 106), new C5911ly1("Algieba", 103), new C5911ly1("Sadaltager", 101), new C5911ly1("Schedar", 100), new C5911ly1("Zubenelgenubi", 100), new C5911ly1("Umbriel", 101), new C5911ly1("Charon", 99), new C5911ly1("Enceladus", 95), new C5911ly1("Algenib", 92), new C5911ly1("Iapetus", 83));
    public static final List b = AbstractC6820pM.i("Zephyr", "Aoede");

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    public static String a(String str, String str2, boolean z) {
        String string;
        Object next;
        Object next2 = null;
        if (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null) {
            string = "Aoede";
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                string = "Aoede";
            }
        }
        if (!str.equalsIgnoreCase(string)) {
            return null;
        }
        if (z) {
            for (Object obj : b) {
                if (!AbstractC8011tn2.n((String) obj, string)) {
                    next2 = obj;
                    break;
                }
            }
            return (String) next2;
        }
        ArrayList arrayList = BM2.c;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((YO2) it.next()).a);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!AbstractC8011tn2.n((String) obj2, string)) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        Map map = a;
        Iterator it2 = map.entrySet().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!AbstractC8011tn2.n((String) ((Map.Entry) next).getKey(), string));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return (String) AbstractC6552oM.I(arrayList3);
        }
        int iIntValue = ((Number) entry.getValue()).intValue();
        Iterator it3 = arrayList3.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                Integer num = (Integer) map.get((String) next2);
                int iAbs = Math.abs((num != null ? num.intValue() : iIntValue) - iIntValue);
                do {
                    Object next3 = it3.next();
                    Integer num2 = (Integer) map.get((String) next3);
                    int iAbs2 = Math.abs((num2 != null ? num2.intValue() : iIntValue) - iIntValue);
                    if (iAbs < iAbs2) {
                        next2 = next3;
                        iAbs = iAbs2;
                    }
                } while (it3.hasNext());
            }
        }
        return (String) next2;
    }
}
