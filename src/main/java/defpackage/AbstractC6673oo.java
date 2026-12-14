package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6673oo {
    public static final Map a = PU0.g(new C5911ly1((char) 2309, "a"), new C5911ly1((char) 2310, "aa"), new C5911ly1((char) 2311, "i"), new C5911ly1((char) 2312, "ii"), new C5911ly1((char) 2313, "u"), new C5911ly1((char) 2314, "uu"), new C5911ly1((char) 2315, "ri"), new C5911ly1((char) 2319, "e"), new C5911ly1((char) 2320, "ai"), new C5911ly1((char) 2323, "o"), new C5911ly1((char) 2324, "au"), new C5911ly1((char) 2321, "o"), new C5911ly1((char) 2317, "e"));
    public static final Map b = PU0.g(new C5911ly1((char) 2366, "aa"), new C5911ly1((char) 2367, "i"), new C5911ly1((char) 2368, "ii"), new C5911ly1((char) 2369, "u"), new C5911ly1((char) 2370, "uu"), new C5911ly1((char) 2371, "ri"), new C5911ly1((char) 2375, "e"), new C5911ly1((char) 2376, "ai"), new C5911ly1((char) 2379, "o"), new C5911ly1((char) 2380, "au"), new C5911ly1((char) 2377, "o"), new C5911ly1((char) 2373, "e"));
    public static final Map c = PU0.g(new C5911ly1((char) 2325, "k"), new C5911ly1((char) 2326, "kh"), new C5911ly1((char) 2327, "g"), new C5911ly1((char) 2328, "gh"), new C5911ly1((char) 2329, "n"), new C5911ly1((char) 2330, "ch"), new C5911ly1((char) 2331, "chh"), new C5911ly1((char) 2332, "j"), new C5911ly1((char) 2333, "jh"), new C5911ly1((char) 2334, "n"), new C5911ly1((char) 2335, "t"), new C5911ly1((char) 2336, "th"), new C5911ly1((char) 2337, "d"), new C5911ly1((char) 2338, "dh"), new C5911ly1((char) 2339, "n"), new C5911ly1((char) 2340, "t"), new C5911ly1((char) 2341, "th"), new C5911ly1((char) 2342, "d"), new C5911ly1((char) 2343, "dh"), new C5911ly1((char) 2344, "n"), new C5911ly1((char) 2346, "p"), new C5911ly1((char) 2347, "ph"), new C5911ly1((char) 2348, "b"), new C5911ly1((char) 2349, "bh"), new C5911ly1((char) 2350, "m"), new C5911ly1((char) 2351, "y"), new C5911ly1((char) 2352, "r"), new C5911ly1((char) 2354, "l"), new C5911ly1((char) 2357, "v"), new C5911ly1((char) 2358, "sh"), new C5911ly1((char) 2359, "sh"), new C5911ly1((char) 2360, "s"), new C5911ly1((char) 2361, "h"), new C5911ly1((char) 2392, "k"), new C5911ly1((char) 2393, "kh"), new C5911ly1((char) 2394, "g"), new C5911ly1((char) 2395, "j"), new C5911ly1((char) 2396, "r"), new C5911ly1((char) 2397, "rh"), new C5911ly1((char) 2398, "f"), new C5911ly1((char) 2399, "y"));
    public static final Set d = e("haan", "haa", "han", "hn", "aan", "haanji", "hanji", "ji", "hmm", "hm", "hum", "hun", "umm", "acha", "achha", "accha", "achcha", "ok", "oke", "okay", "okey", "theek", "thik", "sahi", "uh", "huh", "aha");
    public static final Set e = e("hai", "he", "hae", "hain");
    public static final Set f = e("theek", "thik", "sahi");
    public static final Set g = e("na", "nai", "nahi", "nahin", "nhi", "nehi", "mat", "no", "nope", "jo", "to", "ka", "ki", "ke", "ko", "ja", "tak", "aur", "par", "vo", "wo", "ye", "yeh", "mai", "main", "tum", "ap", "aap", "bolo", "suno", "sun");
    public static final Set h = e("ruko", "roko", "ruk", "rok", "rukiye", "rukjao", "bas", "chup", "stop", "wait", "vet");
    public static final Set i = e("baat", "bata", "batao", "rakh", "rakho", "top");
    public static final List j = AbstractC6820pM.i(new C5911ly1(e("ek"), e("minute", "minut", "minat", "mint")), new C5911ly1(e("rehne", "rahne", "rene"), e("do")));
    public static final Set k = e("kya", "kia", "kiya", "kyu", "kyun", "kyon", "kaise", "kese", "kab", "kahan", "kaun", "kon", "kitna", "kitne", "kitni", "kitana", "kitane", "kitani", "kidhar", "what", "why", "how", "when", "where", "who");

    /* JADX WARN: Code duplicated, block: B:103:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01df  */
    /* JADX WARN: Code duplicated, block: B:116:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:125:0x0208  */
    /* JADX WARN: Code duplicated, block: B:130:0x021c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0226  */
    /* JADX WARN: Code duplicated, block: B:138:0x0239  */
    /* JADX WARN: Code duplicated, block: B:141:0x0243  */
    /* JADX WARN: Code duplicated, block: B:143:0x0251  */
    /* JADX WARN: Code duplicated, block: B:149:0x0265  */
    /* JADX WARN: Code duplicated, block: B:151:0x0271 A[EDGE_INSN: B:151:0x0271->B:152:0x0272 BREAK  A[LOOP:13: B:123:0x0202->B:203:?]] */
    /* JADX WARN: Code duplicated, block: B:193:0x01f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x01ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:? A[LOOP:12: B:114:0x01e3->B:200:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[LOOP:13: B:123:0x0202->B:203:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:? A[LOOP:14: B:131:0x0220->B:206:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x025b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:? A[LOOP:16: B:147:0x025f->B:214:?, LOOP_END, SYNTHETIC] */
    public static C6405no a(String str) {
        boolean zIsEmpty;
        Set set;
        Iterator it;
        Iterator it2;
        Set set2;
        Iterator it3;
        Iterator it4;
        String str2;
        Set set3;
        Iterator it5;
        ArrayList arrayListF = f(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListF, 10));
        Iterator it6 = arrayListF.iterator();
        while (it6.hasNext()) {
            arrayList.add(d((String) it6.next()));
        }
        ArrayList<String> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        int size = f(str).size();
        boolean z = false;
        if (arrayList2.isEmpty()) {
            return size == 0 ? new C6405no(5, 0) : new C6405no(4, size);
        }
        int iMax = Math.max(arrayList2.size(), size);
        if (!arrayList2.isEmpty()) {
            for (String str3 : arrayList2) {
                if (!i.contains(str3)) {
                    Set set4 = h;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        Iterator it7 = set4.iterator();
                        while (it7.hasNext()) {
                            if (c(str3, (String) it7.next())) {
                                return new C6405no(2, iMax);
                            }
                        }
                    }
                }
            }
        }
        for (C5911ly1 c5911ly1 : j) {
            Set set5 = (Set) c5911ly1.O;
            Set set6 = (Set) c5911ly1.P;
            int size2 = arrayList2.size() - 1;
            for (int i2 = 0; i2 < size2; i2++) {
                Set set7 = set5;
                if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                    Iterator it8 = set7.iterator();
                    while (it8.hasNext()) {
                        if (c((String) arrayList2.get(i2), (String) it8.next())) {
                            Set set8 = set6;
                            if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                                Iterator it9 = set8.iterator();
                                while (it9.hasNext()) {
                                    if (c((String) arrayList2.get(i2 + 1), (String) it9.next())) {
                                        return new C6405no(2, iMax);
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                }
            }
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '?' || cCharAt == 65311 || cCharAt == 1567) {
                return new C6405no(3, iMax);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it10 = arrayList2.iterator();
            while (it10.hasNext()) {
                if (k.contains((String) it10.next())) {
                    return new C6405no(3, iMax);
                }
            }
        }
        if (iMax <= 4 && size == arrayList2.size()) {
            if (!arrayList2.isEmpty()) {
                Iterator it11 = arrayList2.iterator();
                while (true) {
                    if (!it11.hasNext()) {
                        zIsEmpty = arrayList2.isEmpty();
                        set = e;
                        if (zIsEmpty) {
                            if (!arrayList2.isEmpty()) {
                                it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    if (!set.contains((String) it.next())) {
                                        if (arrayList2.isEmpty()) {
                                            it2 = arrayList2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    if (set.contains((String) it2.next())) {
                                                        if (arrayList2.isEmpty()) {
                                                            break;
                                                        }
                                                        loop15: while (r14.hasNext()) {
                                                            set2 = f;
                                                            if (set2 instanceof Collection) {
                                                            }
                                                            it3 = set2.iterator();
                                                            while (true) {
                                                                if (it3.hasNext()) {
                                                                    continue;
                                                                } else if (c(str, (String) it3.next())) {
                                                                }
                                                            }
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                                z = true;
                                                break;
                                            }
                                        }
                                        z = true;
                                        break;
                                    }
                                }
                            }
                        } else {
                            it4 = arrayList2.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (!arrayList2.isEmpty()) {
                                        it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            if (!set.contains((String) it.next())) {
                                                if (arrayList2.isEmpty()) {
                                                    it2 = arrayList2.iterator();
                                                    while (true) {
                                                        if (!it2.hasNext()) {
                                                            if (set.contains((String) it2.next())) {
                                                                if (arrayList2.isEmpty()) {
                                                                    break;
                                                                }
                                                                loop15: while (r14.hasNext()) {
                                                                    set2 = f;
                                                                    if (set2 instanceof Collection) {
                                                                    }
                                                                    it3 = set2.iterator();
                                                                    while (true) {
                                                                        if (it3.hasNext()) {
                                                                            continue;
                                                                        } else if (c(str, (String) it3.next())) {
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                                break;
                                                            }
                                                        }
                                                        z = true;
                                                        break;
                                                    }
                                                }
                                                z = true;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    str2 = (String) it4.next();
                                    if (!set.contains(str2)) {
                                        set3 = d;
                                        if (set3 instanceof Collection) {
                                            it5 = set3.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    if (c(str2, (String) it5.next())) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it5 = set3.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    if (c(str2, (String) it5.next())) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (g.contains((String) it11.next())) {
                    }
                }
            } else {
                zIsEmpty = arrayList2.isEmpty();
                set = e;
                if (zIsEmpty) {
                    if (!arrayList2.isEmpty()) {
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            if (!set.contains((String) it.next())) {
                                if (arrayList2.isEmpty()) {
                                    it2 = arrayList2.iterator();
                                    while (true) {
                                        if (!it2.hasNext()) {
                                            if (set.contains((String) it2.next())) {
                                                if (arrayList2.isEmpty()) {
                                                    break;
                                                }
                                                loop15: while (r14.hasNext()) {
                                                    set2 = f;
                                                    if ((set2 instanceof Collection) || !set2.isEmpty()) {
                                                        it3 = set2.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                continue;
                                                            } else if (c(str, (String) it3.next())) {
                                                            }
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                        z = true;
                                        break;
                                    }
                                }
                                z = true;
                                break;
                            }
                        }
                    }
                } else {
                    it4 = arrayList2.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            if (!arrayList2.isEmpty()) {
                                it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    if (!set.contains((String) it.next())) {
                                        if (arrayList2.isEmpty()) {
                                            it2 = arrayList2.iterator();
                                            while (true) {
                                                if (!it2.hasNext()) {
                                                    if (set.contains((String) it2.next())) {
                                                        if (arrayList2.isEmpty()) {
                                                            loop15: for (String str4 : arrayList2) {
                                                                set2 = f;
                                                                if (set2 instanceof Collection) {
                                                                }
                                                                it3 = set2.iterator();
                                                                while (true) {
                                                                    if (it3.hasNext()) {
                                                                        continue;
                                                                    } else if (c(str4, (String) it3.next())) {
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                }
                                                z = true;
                                                break;
                                            }
                                        }
                                        z = true;
                                        break;
                                    }
                                }
                            }
                        } else {
                            str2 = (String) it4.next();
                            if (!set.contains(str2)) {
                                set3 = d;
                                if ((set3 instanceof Collection) || !set3.isEmpty()) {
                                    it5 = set3.iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            if (c(str2, (String) it5.next())) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return new C6405no(z ? 1 : 4, iMax);
    }

    public static int b(String str, String str2) {
        if (AbstractC2894ag3.b(str, str2)) {
            return 0;
        }
        if (str.length() == 0) {
            return str2.length();
        }
        if (str2.length() == 0) {
            return str.length();
        }
        int length = str2.length() + 1;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = i2;
        }
        int[] iArr2 = new int[str2.length() + 1];
        int length2 = str.length();
        if (1 <= length2) {
            int i3 = 1;
            while (true) {
                int[] iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr3;
                iArr[0] = i3;
                int length3 = str2.length();
                if (1 <= length3) {
                    int i4 = 1;
                    while (true) {
                        int i5 = i4 - 1;
                        iArr[i4] = Math.min(iArr2[i4] + 1, Math.min(iArr[i5] + 1, iArr2[i5] + (str.charAt(i3 + (-1)) == str2.charAt(i5) ? 0 : 1)));
                        if (i4 == length3) {
                            break;
                        }
                        i4++;
                    }
                }
                if (i3 == length2) {
                    break;
                }
                i3++;
            }
        }
        return iArr[str2.length()];
    }

    public static boolean c(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        int length = str2.length();
        if (length <= 1) {
            return false;
        }
        if (length <= 4) {
            return (length > 3 || (str.length() != 0 && str.charAt(0) == str2.charAt(0))) && b(str, str2) <= 1;
        }
        return b(str, str2) <= 2;
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 4);
        int i2 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            String str2 = (String) c.get(Character.valueOf(cCharAt));
            if (str2 != null) {
                sb.append(str2);
                int i3 = i2 + 1;
                if (i3 < str.length() && str.charAt(i3) == 2364) {
                    i3 = i2 + 2;
                }
                Character chValueOf = i3 < str.length() ? Character.valueOf(str.charAt(i3)) : null;
                if (chValueOf != null) {
                    if (chValueOf.charValue() == 2381) {
                        i3++;
                    } else {
                        Map map = b;
                        if (map.get(chValueOf) != null) {
                            sb.append((String) map.get(chValueOf));
                            i3++;
                        } else {
                            sb.append('a');
                        }
                    }
                }
                i2 = i3;
            } else {
                String str3 = (String) a.get(Character.valueOf(cCharAt));
                if (str3 != null) {
                    sb.append(str3);
                } else if (cCharAt == 2306 || cCharAt == 2305) {
                    sb.append('n');
                } else if (cCharAt == 2307) {
                    sb.append('h');
                } else if (cCharAt != 2364 && cCharAt != 2381) {
                    sb.append(cCharAt);
                }
                i2++;
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        StringBuilder sb2 = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char cCharAt2 = lowerCase.charAt(i4);
            if ('a' <= cCharAt2 && cCharAt2 < '{') {
                sb2.append(cCharAt2);
            }
        }
        String strReplace = AbstractC8011tn2.r(AbstractC8011tn2.r(sb2.toString(), "ee", "i", false), "oo", "u", false).replace('w', 'v').replace('z', 'j').replace('q', 'k');
        StringBuilder sb3 = new StringBuilder(strReplace.length());
        int length2 = strReplace.length();
        for (int i5 = 0; i5 < length2; i5++) {
            char cCharAt3 = strReplace.charAt(i5);
            if ((cCharAt3 != 'h' || sb3.length() <= 0 || !AbstractC5868ln2.y("kgcjtdpb", sb3.charAt(sb3.length() - 1))) && (sb3.length() <= 0 || sb3.charAt(sb3.length() - 1) != cCharAt3)) {
                sb3.append(cCharAt3);
            }
        }
        return sb3.toString();
    }

    public static Set e(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(d(str));
        }
        return AbstractC6552oM.t0(arrayList);
    }

    public static ArrayList f(String str) {
        byte type;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt) || (type = (byte) Character.getType(cCharAt)) == 6 || type == 8 || type == 7 || cCharAt == '\'') {
                sb.append(cCharAt);
                if (Character.isLetterOrDigit(cCharAt)) {
                    z = true;
                }
            } else {
                if (sb.length() > 0 && z) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
                z = false;
            }
        }
        if (sb.length() > 0 && z) {
            arrayList.add(sb.toString());
        }
        sb.setLength(0);
        return arrayList;
    }

    public static ArrayList g(String str) {
        ArrayList<String> arrayListF = f(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListF, 10));
        for (String str2 : arrayListF) {
            String strD = d(str2);
            if (strD.length() == 0) {
                strD = str2.toLowerCase(Locale.ROOT);
            }
            arrayList.add(strD);
        }
        return arrayList;
    }
}
