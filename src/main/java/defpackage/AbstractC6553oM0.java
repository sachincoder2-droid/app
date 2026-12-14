package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: oM0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6553oM0 {
    public static final List a = AbstractC6820pM.i("sau", "hazaar", "hazar", "hajar", "hajaar", "hundred", "thousand", "सौ", "हजार", "हज़ार");
    public static final List b = AbstractC6820pM.i("auto", "apne aap", "barabar", "baraabar", "meri rating", "mere level", "mere jitna", "mere jitni", "meri tarah", "ऑटो", "ओटो", "अपने आप", "बराबर", "मेरी रेटिंग", "मेरे लेवल", "मेरे जितना");

    /* JADX WARN: Code duplicated, block: B:53:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[LOOP:1: B:30:0x0061->B:55:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [Q50] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static C6285nM0 a(ArrayList arrayList) {
        ?? arrayList2;
        boolean z;
        boolean z2 = true;
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!AbstractC8011tn2.o((String) obj)) {
                    arrayList2.add(obj);
                }
            }
        } else {
            arrayList2 = 0;
        }
        if (arrayList2 == 0) {
            arrayList2 = Q50.O;
        }
        if (arrayList2.isEmpty()) {
            return new C6285nM0(true, true);
        }
        if (arrayList2.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList2.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (c((String) it.next())) {
                z = true;
                break;
            }
        }
        if (arrayList2.isEmpty()) {
            z2 = false;
        } else {
            for (String str : arrayList2) {
                String strB = b(str);
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC5868ln2.x(strB, b((String) it2.next()), false)) {
                        }
                    }
                    if (c(str)) {
                    }
                } else if (c(str)) {
                }
            }
            z2 = false;
        }
        return new C6285nM0(z, z2);
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (2406 <= cCharAt && cCharAt < 2416) {
                sb.append((char) (cCharAt - 2358));
            } else if (cCharAt != 2364) {
                if (cCharAt == 2395) {
                    sb.append((char) 2332);
                } else {
                    sb.append(cCharAt);
                }
            }
        }
        return sb.toString();
    }

    public static boolean c(String str) {
        String strB = b(str);
        if (Pattern.compile("\\d{3,}").matcher(strB).find() || Pattern.compile("\\d(\\.\\d)?\\s?k\\b").matcher(strB).find()) {
            return true;
        }
        List list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Pattern.compile("(^|[^\\p{L}\\p{M}])" + Pattern.quote(b((String) it.next())) + "($|[^\\p{L}\\p{M}])").matcher(strB).find()) {
                    return true;
                }
            }
        }
        return false;
    }
}
