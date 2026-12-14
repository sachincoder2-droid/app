package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: vl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8538vl1 {
    public static final Map a = PU0.g(new C5911ly1(21, "k"), new C5911ly1(22, "kh"), new C5911ly1(23, "g"), new C5911ly1(24, "gh"), new C5911ly1(25, "ng"), new C5911ly1(26, "ch"), new C5911ly1(27, "chh"), new C5911ly1(28, "j"), new C5911ly1(29, "jh"), new C5911ly1(30, "n"), new C5911ly1(31, "t"), new C5911ly1(32, "th"), new C5911ly1(33, "d"), new C5911ly1(34, "dh"), new C5911ly1(35, "n"), new C5911ly1(36, "t"), new C5911ly1(37, "th"), new C5911ly1(38, "d"), new C5911ly1(39, "dh"), new C5911ly1(40, "n"), new C5911ly1(41, "n"), new C5911ly1(42, "p"), new C5911ly1(43, "f"), new C5911ly1(44, "b"), new C5911ly1(45, "bh"), new C5911ly1(46, "m"), new C5911ly1(47, "y"), new C5911ly1(48, "r"), new C5911ly1(49, "r"), new C5911ly1(50, "l"), new C5911ly1(51, "l"), new C5911ly1(52, "l"), new C5911ly1(53, "v"), new C5911ly1(54, "sh"), new C5911ly1(55, "sh"), new C5911ly1(56, "s"), new C5911ly1(57, "h"), new C5911ly1(88, "k"), new C5911ly1(89, "kh"), new C5911ly1(90, "g"), new C5911ly1(91, "j"), new C5911ly1(92, "r"), new C5911ly1(93, "r"), new C5911ly1(94, "f"), new C5911ly1(95, "y"));
    public static final Map b = PU0.g(new C5911ly1(33, "r"), new C5911ly1(34, "r"), new C5911ly1(43, "f"), new C5911ly1(47, "y"));
    public static final Map c = PU0.g(new C5911ly1(5, "a"), new C5911ly1(6, "aa"), new C5911ly1(7, "i"), new C5911ly1(8, "ee"), new C5911ly1(9, "u"), new C5911ly1(10, "oo"), new C5911ly1(11, "ri"), new C5911ly1(13, "e"), new C5911ly1(14, "e"), new C5911ly1(15, "e"), new C5911ly1(16, "ai"), new C5911ly1(17, "o"), new C5911ly1(18, "o"), new C5911ly1(19, "o"), new C5911ly1(20, "au"));
    public static final Map d = PU0.g(new C5911ly1(62, "aa"), new C5911ly1(63, "i"), new C5911ly1(64, "ee"), new C5911ly1(65, "u"), new C5911ly1(66, "oo"), new C5911ly1(67, "ri"), new C5911ly1(69, "e"), new C5911ly1(70, "e"), new C5911ly1(71, "e"), new C5911ly1(72, "ai"), new C5911ly1(73, "o"), new C5911ly1(74, "o"), new C5911ly1(75, "o"), new C5911ly1(76, "au"));
    public static final Set e = B52.i(35, 40, 46, 47, 48, 50, 53);
    public static final C3208br2 f = new C3208br2(EZ0.j0);
    public static final C3208br2 g = new C3208br2(EZ0.i0);
    public static final C3208br2 h = new C3208br2(EZ0.h0);

    public static String a(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                str = Normalizer.normalize(str, Normalizer.Form.NFD);
                break;
            }
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char lowerCase = Character.toLowerCase(str.charAt(i2));
            if (('a' <= lowerCase && lowerCase < '{') || ('0' <= lowerCase && lowerCase < ':')) {
                sb.append(lowerCase);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == 'o') {
                cCharAt = 'a';
            } else if (cCharAt == 'v') {
                cCharAt = 'b';
            } else if (cCharAt == 'y') {
                cCharAt = 'j';
            }
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt || Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static int c(String str, int i, int i2, int i3, String str2, int i4, ArrayList arrayList) {
        int i5 = i + 1;
        if (i5 < i2 && !f(str.charAt(i5)) && (str.charAt(i5) & 127) == 60) {
            String str3 = (String) b.get(Integer.valueOf(i4));
            if (str3 != null) {
                str2 = str3;
            }
            i5 = i + 2;
        } else if (i3 == 2432 && i4 == 47 && (!(!arrayList.isEmpty()) || !((C8002tl1) AbstractC1329Mu.d(arrayList, 1)).d)) {
            str2 = "j";
        }
        String str4 = str2;
        while (i5 < i2 && f(str.charAt(i5))) {
            i5++;
        }
        int iCharAt = i5 < i2 ? str.charAt(i5) & 127 : -1;
        String str5 = (String) d.get(Integer.valueOf(iCharAt));
        if (str5 != null) {
            arrayList.add(new C8002tl1(str4, str5, false, false, i4, 12));
        } else {
            if (iCharAt != 77) {
                arrayList.add(new C8002tl1(str4, "a", true, false, i4, 8));
                return i5;
            }
            arrayList.add(new C8002tl1(str4, "", false, true, i4, 4));
        }
        return i5 + 1;
    }

    public static String d(String str) {
        boolean z;
        int i;
        if (str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= length) {
                break;
            }
            char cCharAt = str.charAt(i2);
            if (sb.length() <= 0 || sb.charAt(sb.length() - 1) != cCharAt || e(cCharAt) || Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
            i2++;
        }
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(string.length());
        int i3 = 0;
        while (true) {
            char c2 = 'k';
            if (i3 >= string.length()) {
                break;
            }
            char cCharAt2 = string.charAt(i3);
            int i4 = i3 + 1;
            char cCharAt3 = i4 < string.length() ? string.charAt(i4) : ' ';
            if (cCharAt2 == 'c' && cCharAt3 == 'h') {
                sb2.append('c');
                i3 += 2;
            } else {
                if (cCharAt2 != 'c') {
                    c2 = cCharAt2;
                } else if (cCharAt3 == 'e' || cCharAt3 == 'i' || cCharAt3 == 'y') {
                    c2 = 's';
                }
                sb2.append(c2);
                i3 = i4;
            }
        }
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(sb2.toString(), "sh", "s", false), "kh", "k", false), "gh", "g", false), "jh", "j", false), "th", "t", false), "dh", "d", false), "bh", "b", false), "ph", "f", false), "x", "ks", false).replace('q', 'k').replace('z', 'j'), "aa", "a", false), "ee", "i", false), "ii", "i", false), "oo", "u", false), "uu", "u", false);
        StringBuilder sb3 = new StringBuilder(strR.length());
        int i5 = 0;
        while (i5 < strR.length()) {
            char cCharAt4 = strR.charAt(i5);
            int i6 = i5 + 1;
            char cCharAt5 = i6 < strR.length() ? strR.charAt(i6) : ' ';
            int i7 = i5 + 2;
            char cCharAt6 = i7 < strR.length() ? strR.charAt(i7) : ' ';
            boolean z3 = i7 == strR.length() ? z : z2;
            boolean z4 = (e(cCharAt6) || cCharAt6 == 'y') ? z2 : z;
            if ((cCharAt4 == 'a' || cCharAt4 == 'e') && ((cCharAt5 == 'i' || cCharAt5 == 'y') && z4)) {
                sb3.append('e');
                i5 = i7;
                z2 = false;
            } else {
                if ((cCharAt4 == 'a' || cCharAt4 == 'o') && ((cCharAt5 == 'u' || cCharAt5 == 'w') && z4)) {
                    sb3.append('o');
                } else if (cCharAt4 == 'o' && ((cCharAt5 == 'i' || cCharAt5 == 'y') && z3)) {
                    sb3.append('e');
                } else if ((cCharAt4 == 'a' || cCharAt4 == 'e') && cCharAt5 == 'o' && z3 && i5 > 0) {
                    sb3.append(cCharAt4);
                    sb3.append('v');
                } else {
                    if (cCharAt4 == 'e' && cCharAt5 == 'r' && z4) {
                        if (z3) {
                            int i8 = 0;
                            while (true) {
                                if (i8 < sb3.length()) {
                                    if (!e(sb3.charAt(i8))) {
                                        i8++;
                                    }
                                }
                            }
                        }
                        sb3.append("ar");
                    }
                    sb3.append(cCharAt4);
                    i5 = i6;
                    z2 = false;
                    z = true;
                }
                i5 = i7;
                z2 = false;
                z = true;
            }
        }
        String strReplace = sb3.toString().replace('w', 'v');
        StringBuilder sb4 = new StringBuilder(strReplace.length());
        int length2 = strReplace.length();
        int i9 = 0;
        while (i9 < length2) {
            char cCharAt7 = strReplace.charAt(i9);
            if (cCharAt7 != 'y') {
                sb4.append(cCharAt7);
            } else {
                char cCharAt8 = i9 > 0 ? strReplace.charAt(i9 - 1) : ' ';
                int i10 = i9 + 1;
                char cCharAt9 = i10 < strReplace.length() ? strReplace.charAt(i10) : ' ';
                if (i9 == 0) {
                    sb4.append(cCharAt7);
                } else if (i9 == strReplace.length() - 1 || !e(cCharAt8)) {
                    sb4.append('i');
                } else if (cCharAt8 != 'i' || !e(cCharAt9)) {
                    sb4.append(cCharAt7);
                }
            }
            i9++;
        }
        String string2 = sb4.toString();
        if (string2.length() > 3) {
            i = 0;
            if (AbstractC8011tn2.l(string2, "ie", false)) {
                string2 = string2.substring(0, string2.length() - 1);
            }
        } else {
            i = 0;
        }
        StringBuilder sb5 = new StringBuilder(string2.length());
        int length3 = string2.length();
        while (i < length3) {
            char cCharAt10 = string2.charAt(i);
            i++;
            char cCharAt11 = i < string2.length() ? string2.charAt(i) : ' ';
            if (cCharAt10 == 'm' && (cCharAt11 == 'p' || cCharAt11 == 'b' || cCharAt11 == 'f')) {
                cCharAt10 = 'n';
            }
            if (sb5.length() == 0 || sb5.charAt(sb5.length() - 1) != cCharAt10 || Character.isDigit(cCharAt10)) {
                sb5.append(cCharAt10);
            }
        }
        if (sb5.length() >= 5 && sb5.charAt(sb5.length() - 1) == 'h' && e(sb5.charAt(sb5.length() - 2))) {
            sb5.setLength(sb5.length() - 1);
        }
        return sb5.toString();
    }

    public static boolean e(char c2) {
        return c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u';
    }

    public static boolean f(char c2) {
        return c2 == 8205 || c2 == 8204;
    }

    public static String g(String str) {
        C8270ul1 c8270ul1 = (C8270ul1) AbstractC6552oM.K(q(str));
        String str2 = c8270ul1 != null ? c8270ul1.c : null;
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x024c  */
    public static String h(String str) {
        int i;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            char c2 = 2304;
            if (2304 <= cCharAt) {
                char c3 = 3456;
                if (cCharAt < 3456) {
                    StringBuilder sb = new StringBuilder(str.length() + 8);
                    int length = str.length();
                    int iE = 0;
                    while (iE < length) {
                        char cCharAt2 = str.charAt(iE);
                        int i3 = (c2 > cCharAt2 || cCharAt2 >= c3) ? -1 : cCharAt2 & (-128);
                        if (i3 < 0) {
                            iE = AbstractC3708dj.e(str, iE, sb, iE, 1);
                        } else {
                            int i4 = iE;
                            while (i4 < length) {
                                char cCharAt3 = str.charAt(i4);
                                if (((c2 > cCharAt3 || cCharAt3 >= c3) ? -1 : cCharAt3 & (-128)) != i3 && (!f(str.charAt(i4)) || i4 <= iE)) {
                                    break;
                                }
                                i4++;
                            }
                            ArrayList<C8002tl1> arrayList = new ArrayList();
                            int iC = iE;
                            while (iC < i4) {
                                char cCharAt4 = str.charAt(iC);
                                if (!f(cCharAt4)) {
                                    int i5 = cCharAt4 & 127;
                                    if (i3 == 2432) {
                                        if (i5 == 78) {
                                            arrayList.add(new C8002tl1("t", "", false, true, 36, 4));
                                        } else if (i5 == 112) {
                                            iC = c(str, iC, i4, i3, "r", 48, arrayList);
                                        } else if (i5 == 113) {
                                            iC = c(str, iC, i4, i3, "v", 53, arrayList);
                                        }
                                    }
                                    if (i3 == 2560) {
                                        if (i5 == 112) {
                                            arrayList.add(new C8002tl1("n", "", false, false, 0, 28));
                                        } else if (i5 == 113) {
                                        }
                                    }
                                    String str2 = (String) a.get(Integer.valueOf(i5));
                                    if (str2 != null) {
                                        iC = (i5 == 28 && (i = iC + 2) < i4 && (str.charAt(iC + 1) & 127) == 77 && (str.charAt(i) & 127) == 30) ? c(str, i, i4, i3, "gy", 30, arrayList) : c(str, iC, i4, i3, str2, i5, arrayList);
                                    } else {
                                        String str3 = (String) c.get(Integer.valueOf(i5));
                                        if (str3 == null) {
                                            str3 = (String) d.get(Integer.valueOf(i5));
                                        }
                                        String str4 = str3;
                                        if (str4 != null) {
                                            arrayList.add(new C8002tl1("", str4, false, false, 0, 28));
                                        } else if (i5 == 2) {
                                            int i6 = iC + 1;
                                            if (i6 >= i4 || f(str.charAt(i6)) || (str.charAt(i6) & 127) != 57) {
                                                arrayList.add(new C8002tl1((i3 != 2432 || i6 < i4) ? "n" : "ng", "", false, false, 0, 28));
                                            } else {
                                                iC = c(str, i6, i4, i3, "ng", 23, arrayList);
                                            }
                                        } else if (i5 == 1) {
                                            if (i3 != 2432 && iC + 1 < i4) {
                                                arrayList.add(new C8002tl1("n", "", false, false, 0, 28));
                                            }
                                        } else if (i5 != 3 && i5 != 77 && i5 != 60) {
                                            if (102 > i5 || i5 >= 112) {
                                                arrayList.add(new C8002tl1(" ", "", false, false, 0, 28));
                                            } else {
                                                arrayList.add(new C8002tl1(String.valueOf((char) (i5 - 54)), "", false, false, 0, 28));
                                            }
                                        }
                                        iC++;
                                    }
                                }
                                iC++;
                            }
                            if (i3 < 2944) {
                                int size = arrayList.size();
                                int i7 = size - 1;
                                if (i7 > 0 && ((C8002tl1) arrayList.get(i7)).c) {
                                    C8002tl1 c8002tl1 = (C8002tl1) arrayList.get(i7);
                                    if (!((C8002tl1) arrayList.get(size - 2)).d) {
                                        c8002tl1.b = "";
                                        c8002tl1.c = false;
                                    } else if (i3 != 2432 && i3 != 2816) {
                                        if (!e.contains(Integer.valueOf(c8002tl1.e))) {
                                            c8002tl1.b = "";
                                            c8002tl1.c = false;
                                        }
                                    }
                                }
                                if (i3 != 2432 && i3 != 2816) {
                                    for (int i8 = size - 2; i8 > 0; i8--) {
                                        C8002tl1 c8002tl2 = (C8002tl1) arrayList.get(i8);
                                        if (c8002tl2.c && c8002tl2.e >= 0 && ((C8002tl1) arrayList.get(i8 - 1)).b.length() != 0) {
                                            int i9 = i8 + 1;
                                            if (((C8002tl1) arrayList.get(i9)).e >= 0 && !((C8002tl1) arrayList.get(i9)).f) {
                                                while (i9 < i7 && ((C8002tl1) arrayList.get(i9)).d) {
                                                    int i10 = i9 + 1;
                                                    if (((C8002tl1) arrayList.get(i10)).e < 0) {
                                                        break;
                                                    }
                                                    i9 = i10;
                                                }
                                                if (((C8002tl1) arrayList.get(i9)).b.length() != 0) {
                                                    c8002tl2.b = "";
                                                    c8002tl2.c = false;
                                                    c8002tl2.f = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            for (C8002tl1 c8002tl3 : arrayList) {
                                sb.append(c8002tl3.a);
                                sb.append(c8002tl3.b);
                            }
                            iE = i4;
                            c2 = 2304;
                            c3 = 3456;
                        }
                    }
                    return sb.toString();
                }
            }
        }
        return str;
    }

    public static boolean i(List list, List list2) {
        if (list.isEmpty() || list.size() > list2.size()) {
            return false;
        }
        Iterable iterableE = AbstractC6820pM.e(list);
        if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
            YB0 it = iterableE.iterator();
            while (it.Q) {
                int iA = it.a();
                if (!m((C8270ul1) list.get(iA), (C8270ul1) list2.get(iA), true)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static EnumC8183uS j(C8270ul1 c8270ul1) {
        List list = C8451vS.a;
        EnumC8183uS enumC8183uSF = C8451vS.f(c8270ul1.b);
        if (enumC8183uSF != null) {
            return enumC8183uSF;
        }
        int i = c8270ul1.d;
        if (i == 0 || i == 1) {
            return null;
        }
        String str = c8270ul1.c;
        if (str.length() < 3) {
            return null;
        }
        return (EnumC8183uS) ((Map) f.getValue()).get(str);
    }

    public static boolean k(List list, List list2, boolean z) {
        if (list.isEmpty() || list2.isEmpty()) {
            return false;
        }
        if (list.size() == list2.size()) {
            Iterable iterableE = AbstractC6820pM.e(list);
            if (!(iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                YB0 it = iterableE.iterator();
                while (it.Q) {
                    int iA = it.a();
                    if (!m((C8270ul1) list.get(iA), (C8270ul1) list2.get(iA), z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        String strQ = AbstractC6552oM.Q(list, "", null, null, C1371Ne1.t0, 30);
        if (strQ.length() >= 2 && strQ.equals(AbstractC6552oM.Q(list2, "", null, null, C1371Ne1.q0, 30))) {
            return true;
        }
        if (z && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C8270ul1 c8270ul1 = (C8270ul1) it2.next();
                if (!list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (c8270ul1.d == ((C8270ul1) it3.next()).d) {
                            return false;
                        }
                    }
                }
            }
        }
        String strQ2 = AbstractC6552oM.Q(list, "", null, null, C1371Ne1.s0, 30);
        return strQ2.length() >= 2 && strQ2.equals(AbstractC6552oM.Q(list2, "", null, null, C1371Ne1.r0, 30));
    }

    public static boolean l(String str, String str2) {
        if (str.length() < 4 || str2.length() < 4) {
            return false;
        }
        String strO = o(str);
        return strO.length() >= 3 && strO.equals(o(str2));
    }

    public static boolean m(C8270ul1 c8270ul1, C8270ul1 c8270ul2, boolean z) {
        if (AbstractC2894ag3.b(c8270ul1.b, c8270ul2.b)) {
            return true;
        }
        int i = c8270ul1.d;
        int i2 = c8270ul2.d;
        if ((z && i == i2) || i == 1 || i2 == 1) {
            return false;
        }
        EnumC8183uS enumC8183uSJ = j(c8270ul1);
        EnumC8183uS enumC8183uSJ2 = j(c8270ul2);
        String str = c8270ul1.c;
        String str2 = c8270ul2.c;
        if (enumC8183uSJ == null && enumC8183uSJ2 == null) {
            if (AbstractC2894ag3.b(str, str2)) {
                return true;
            }
            if (i != 2432 && i2 != 2432) {
                return l(str, str2);
            }
            String strB = b(str);
            String strB2 = b(str2);
            return strB.equals(strB2) || l(strB, strB2);
        }
        if (enumC8183uSJ != enumC8183uSJ2) {
            return false;
        }
        if (AbstractC2894ag3.b(str, str2)) {
            return true;
        }
        if (str.length() == str2.length() && str.length() >= 3) {
            int length = str.length();
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (str.charAt(i4) == str2.charAt(i4) || (e(str.charAt(i4)) && e(str2.charAt(i4)) && (i3 = i3 + 1) <= 1)) {
                }
            }
            if (i3 == 1) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList n(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i <= str.length()) {
            int iCodePointAt = i < str.length() ? str.codePointAt(i) : -1;
            int type = iCodePointAt >= 0 ? Character.getType(iCodePointAt) : -1;
            int iCharCount = 1;
            boolean z = type == 6 || type == 8 || type == 7;
            if (iCodePointAt >= 0 && Character.isLetterOrDigit(iCodePointAt)) {
                sb.appendCodePoint(iCodePointAt);
            } else if (iCodePointAt < 0 || !z) {
                if (iCodePointAt != 8205 && iCodePointAt != 8204 && sb.length() > 0) {
                    AbstractC3708dj.q(sb, arrayList, 0);
                }
            } else if (sb.length() > 0) {
                sb.appendCodePoint(iCodePointAt);
            }
            if (iCodePointAt >= 0) {
                iCharCount = Character.charCount(iCodePointAt);
            }
            i += iCharCount;
        }
        return arrayList;
    }

    public static String o(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != 'a' || i <= 0 || i >= str.length() - 1) {
                sb.append(str.charAt(i));
            }
        }
        int length2 = sb.length() - 1;
        for (int i2 = 0; i2 < length2; i2++) {
            if (sb.charAt(i2) == 'm') {
                int i3 = i2 + 1;
                if (sb.charAt(i3) == 'p' || sb.charAt(i3) == 'b' || sb.charAt(i3) == 'f') {
                    sb.setCharAt(i2, 'n');
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0109 A[PHI: r2
  0x0109: PHI (r2v11 java.lang.String) = (r2v10 java.lang.String), (r2v15 java.lang.String) binds: [B:83:0x0123, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    public static C8270ul1 p(String str) {
        int i;
        int i2;
        String strD;
        String str2;
        int i3;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        int i4 = 2;
        while (true) {
            i = 0;
            if (i4 >= length) {
                break;
            }
            if (lowerCase.charAt(i4) == lowerCase.charAt(i4 - 1) && lowerCase.charAt(i4) == lowerCase.charAt(i4 - 2) && Character.isLetter(lowerCase.charAt(i4))) {
                StringBuilder sb = new StringBuilder(lowerCase.length());
                for (int i5 = 0; i5 < lowerCase.length(); i5 = i3) {
                    i3 = i5;
                    while (i3 < lowerCase.length() && lowerCase.charAt(i3) == lowerCase.charAt(i5)) {
                        i3++;
                    }
                    if (i3 - i5 < 3 || !Character.isLetter(lowerCase.charAt(i5))) {
                        sb.append((CharSequence) lowerCase, i5, i3);
                    } else {
                        sb.append(lowerCase.charAt(i5));
                    }
                }
                lowerCase = sb.toString();
                break;
            }
            i4++;
        }
        int length2 = lowerCase.length();
        int i6 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (i6 >= length2) {
                if (z) {
                    i = 1;
                } else if (!z2 && z3) {
                    i = -1;
                }
                i2 = i;
                break;
            }
            char cCharAt = lowerCase.charAt(i6);
            if (2304 <= cCharAt && cCharAt < 3456) {
                if (2304 <= cCharAt && cCharAt < 3456) {
                    i2 = cCharAt & (-128);
                    break;
                }
                i2 = -1;
                break;
            }
            if ((1536 <= cCharAt && cCharAt < 1920) || ((2208 <= cCharAt && cCharAt < 2304) || (64336 <= cCharAt && cCharAt < 65280))) {
                z = true;
            } else if (Character.isLetter(cCharAt) && cCharAt >= 592) {
                z3 = true;
            } else if (Character.isLetterOrDigit(cCharAt)) {
                z2 = true;
            }
            i6++;
        }
        if (i2 != -1) {
            C3208br2 c3208br2 = h;
            if (i2 == 0) {
                strD = d(a(lowerCase));
                str2 = (String) ((Map) c3208br2.getValue()).get(strD);
                if (str2 != null) {
                    strD = str2;
                }
            } else if (i2 != 1) {
                strD = d(a(h(lowerCase)));
                String str3 = (String) ((Map) g.getValue()).get(strD);
                if (str3 == null) {
                    str2 = (String) ((Map) c3208br2.getValue()).get(strD);
                    if (str2 != null) {
                        strD = str2;
                    }
                } else {
                    strD = str3;
                }
            } else {
                strD = lowerCase;
            }
        } else {
            strD = "";
        }
        if (strD.length() == 0) {
            return null;
        }
        return new C8270ul1(i2, str, lowerCase, strD);
    }

    public static List q(String str) {
        if (str.length() == 0) {
            return Q50.O;
        }
        ArrayList arrayListN = n(Normalizer.normalize(str, Normalizer.Form.NFKC));
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            C8270ul1 c8270ul1P = p((String) it.next());
            if (c8270ul1P != null) {
                arrayList.add(c8270ul1P);
            }
        }
        return arrayList;
    }
}
