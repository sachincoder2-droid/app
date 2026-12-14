package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: renamed from: ks1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5619ks1 {
    public static final Map a = PU0.g(new C5911ly1("story", "sad"), new C5911ly1("kahani", "sad"), new C5911ly1("narrate", "sad"));
    public static final Map b = PU0.g(new C5911ly1("jealous", "sulk"), new C5911ly1("flirty", "tease"), new C5911ly1("sleepy", "calm"), new C5911ly1("worried", "sad"), new C5911ly1("longing", "sad"), new C5911ly1("proud", "happy"));
    public static final boolean[] c;
    public static final String d;

    static {
        boolean[] zArr = new boolean[128];
        for (ZB0 zb0 : AbstractC6820pM.i(new ZB0(2305, 2307, 1), new ZB0(2309, 2315, 1), new ZB0(2317, 2321, 1), new ZB0(2323, 2362, 1), new ZB0(2364, 2371, 1), new ZB0(2373, 2381, 1), new ZB0(2387, 2387, 1), new ZB0(2392, 2400, 1))) {
            int i = zb0.O;
            int i2 = zb0.P;
            if (i <= i2) {
                while (true) {
                    zArr[i - 2304] = true;
                    if (i != i2) {
                        i++;
                    }
                }
            }
        }
        c = zArr;
        d = "\u0013.";
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (AbstractC1730Qq0.h(cCharAt)) {
                z = sb.length() > 0;
            } else {
                if (z) {
                    sb.append(' ');
                }
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static boolean b(char c2) {
        return c2 == '?' || c2 == '!' || c2 == '.' || c2 == '\n' || c2 == 2404 || c2 == 8230;
    }

    public static boolean c(int i) {
        return 2304 <= i && i < 2432 && c[i - 2304];
    }

    public static String d(String str, Set set) {
        String str2;
        if (str == null) {
            str = "";
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zH = AbstractC1730Qq0.h(str.charAt(!z ? i : length));
            if (z) {
                if (!zH) {
                    break;
                }
                length--;
            } else if (zH) {
                i++;
            } else {
                z = true;
            }
        }
        String lowerCase = str.subSequence(i, length + 1).toString().toLowerCase(Locale.ROOT);
        String str3 = (String) a.get(lowerCase);
        if (str3 != null) {
            lowerCase = str3;
        }
        if (set.contains(lowerCase)) {
            return lowerCase;
        }
        String str4 = (String) b.get(lowerCase);
        if (str4 != null) {
            lowerCase = str4;
        }
        if (set.contains(lowerCase)) {
            return lowerCase;
        }
        return (set.contains("neutral") || (str2 = (String) AbstractC6552oM.Y(set)) == null) ? "neutral" : str2;
    }

    public static InterfaceC5084is1 e(String str, String str2, Set set) {
        char cCharAt;
        char cCharAt2;
        String str3;
        String str4;
        int i = 0;
        String strR = AbstractC8011tn2.r(str, "\r", "", false);
        int i2 = 0;
        while (true) {
            int length = strR.length();
            C4817hs1 c4817hs1 = C4817hs1.a;
            if (i2 >= length) {
                return c4817hs1;
            }
            if (!AbstractC1730Qq0.h(strR.charAt(i2))) {
                C5766lQ1 c5766lQ1 = new C5766lQ1();
                c5766lQ1.O = d(str2, set);
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                C5766lQ1 c5766lQ2 = new C5766lQ1();
                int i3 = i;
                while (i3 < strR.length() && c5766lQ2.O == null) {
                    int i4 = -1;
                    if (strR.charAt(i3) == '[') {
                        int i5 = i3 + 1;
                        int i6 = i5;
                        while (i6 < strR.length() && (('a' <= (cCharAt = strR.charAt(i6)) && cCharAt < '{') || (('A' <= (cCharAt2 = strR.charAt(i6)) && cCharAt2 < '[') || strR.charAt(i6) == '_'))) {
                            i6++;
                        }
                        if (i6 > i5 && i6 < strR.length() && strR.charAt(i6) == ']') {
                            i4 = i6 + 1;
                        }
                    }
                    int i7 = i4;
                    if (i7 > 0) {
                        f(c5766lQ2, sb, false, arrayList, c5766lQ1, "");
                        String lowerCase = strR.substring(i3 + 1, i7 - 1).toLowerCase(Locale.ROOT);
                        Object obj = (String) a.get(lowerCase);
                        if (obj == null) {
                            obj = lowerCase;
                        }
                        if (set.contains(obj) || b.containsKey(lowerCase)) {
                            c5766lQ1.O = d(lowerCase, set);
                        }
                        i3 = i7;
                    } else {
                        char cCharAt3 = strR.charAt(i3);
                        if (b(cCharAt3)) {
                            boolean z = false;
                            boolean z2 = false;
                            boolean z3 = false;
                            while (i3 < strR.length() && b(strR.charAt(i3))) {
                                char cCharAt4 = strR.charAt(i3);
                                if (cCharAt4 != '\n' && cCharAt4 != 8230) {
                                    z3 = true;
                                }
                                if (cCharAt4 == '?') {
                                    z = true;
                                }
                                if (cCharAt4 == '!') {
                                    z2 = true;
                                }
                                i3++;
                            }
                            if (z) {
                                str4 = "?";
                            } else if (z2) {
                                str4 = "!";
                            } else {
                                if (z3) {
                                    str4 = "।";
                                } else {
                                    str3 = "";
                                }
                                f(c5766lQ2, sb, false, arrayList, c5766lQ1, str3);
                            }
                            str3 = str4;
                            f(c5766lQ2, sb, false, arrayList, c5766lQ1, str3);
                        } else {
                            sb.append(cCharAt3);
                            i3++;
                        }
                    }
                }
                if (c5766lQ2.O == null) {
                    f(c5766lQ2, sb, false, arrayList, c5766lQ1, "");
                }
                List list = (List) c5766lQ2.O;
                if (list != null) {
                    return new C4549gs1(AbstractC6552oM.l0(list, 20));
                }
                return arrayList.isEmpty() ? c4817hs1 : new C4281fs1(arrayList);
            }
            i2++;
            i = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0244  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ac A[DONT_INVERT, FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    public static final void f(C5766lQ1 c5766lQ1, StringBuilder sb, boolean z, ArrayList arrayList, C5766lQ1 c5766lQ2, String str) {
        int type;
        char cCharAt;
        if (c5766lQ1.O != null) {
            sb.setLength(0);
            return;
        }
        boolean z2 = !z;
        StringBuilder sb2 = new StringBuilder(sb.length());
        int i = 0;
        while (i < sb.length()) {
            int iCodePointAt = Character.codePointAt(sb, i);
            int iCharCount = Character.charCount(iCodePointAt) + i;
            boolean z3 = z2 && (iCodePointAt == 39 || iCodePointAt == 8217 || iCodePointAt == 8216 || iCodePointAt == 700) && i > 0 && c(sb.charAt(i - 1)) && iCharCount < sb.length() && c(sb.charAt(iCharCount));
            if (iCodePointAt != 34 && iCodePointAt != 35 && iCodePointAt != 60 && iCodePointAt != 62 && iCodePointAt != 91 && iCodePointAt != 93 && iCodePointAt != 65039 && iCodePointAt != 95 && iCodePointAt != 96 && iCodePointAt != 8216 && iCodePointAt != 8217 && iCodePointAt != 8220 && iCodePointAt != 8221) {
                switch (iCodePointAt) {
                    default:
                        switch (iCodePointAt) {
                            default:
                                if ((126976 > iCodePointAt || iCodePointAt >= 129792) && (9728 > iCodePointAt || iCodePointAt >= 10176)) {
                                    sb2.appendCodePoint(iCodePointAt);
                                    break;
                                }
                            case 123:
                            case 124:
                            case 125:
                            case 126:
                                if (z3) {
                                    sb2.appendCodePoint(iCodePointAt);
                                } else {
                                    sb2.append(' ');
                                }
                                break;
                        }
                    case 40:
                    case 41:
                    case 42:
                        if (z3) {
                            sb2.append(' ');
                        } else {
                            sb2.appendCodePoint(iCodePointAt);
                        }
                        break;
                }
            } else if (z3) {
                sb2.append(' ');
            } else {
                sb2.appendCodePoint(iCodePointAt);
            }
            i = iCharCount;
        }
        String string = sb2.toString();
        sb.setLength(0);
        String strM = AbstractC1730Qq0.m(string);
        TreeSet treeSet = null;
        int i2 = 0;
        while (i2 < strM.length()) {
            char cCharAt2 = strM.charAt(i2);
            if (('a' > cCharAt2 || cCharAt2 >= '{') && ('A' > cCharAt2 || cCharAt2 >= '[')) {
                i2++;
            } else {
                int i3 = i2 + 1;
                for (char c2 = '{'; i3 < strM.length() && (('a' <= (cCharAt = strM.charAt(i3)) && cCharAt < c2) || (('A' <= cCharAt && cCharAt < '[') || strM.charAt(i3) == '\'' || strM.charAt(i3) == '-' || strM.charAt(i3) == 8217)); c2 = '{') {
                    i3++;
                }
                if (treeSet == null) {
                    treeSet = new TreeSet();
                }
                treeSet.add(strM.substring(i2, i3));
                i2 = i3;
            }
        }
        Collection collectionQ0 = treeSet != null ? AbstractC6552oM.q0(treeSet) : Q50.O;
        if (!collectionQ0.isEmpty()) {
            c5766lQ1.O = collectionQ0;
            return;
        }
        if (z) {
            String strA = a(a(strM).concat(str));
            for (int i4 = 0; i4 < strA.length(); i4++) {
                char cCharAt3 = strA.charAt(i4);
                if (2304 <= cCharAt3 && cCharAt3 < 2432) {
                    arrayList.add(new C5351js1((String) c5766lQ2.O, strA));
                    return;
                }
            }
            return;
        }
        StringBuilder sb3 = new StringBuilder(strM.length());
        int length = strM.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt4 = strM.charAt(i5);
            if (cCharAt4 == '!' || cCharAt4 == ',' || cCharAt4 == '.' || cCharAt4 == '?' || cCharAt4 == 1548 || cCharAt4 == 2404 || cCharAt4 == 8230 || cCharAt4 == ':' || cCharAt4 == ';' || cCharAt4 == 8211 || cCharAt4 == 8212) {
                cCharAt4 = ' ';
            }
            sb3.append(cCharAt4);
        }
        String string2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder(string2.length() + 4);
        int i6 = 0;
        while (i6 < string2.length()) {
            int iCodePointAt2 = Character.codePointAt(string2, i6);
            int iCharCount2 = Character.charCount(iCodePointAt2) + i6;
            if (c(iCodePointAt2)) {
                sb4.appendCodePoint(iCodePointAt2);
            } else {
                C1522Oq0 c1522Oq0 = AbstractC1730Qq0.a;
                if (AbstractC1730Qq0.h(string2.charAt(i6))) {
                    sb4.append(' ');
                } else {
                    if (iCodePointAt2 != 8204 && iCodePointAt2 != 8205 && iCodePointAt2 != 8288 && iCodePointAt2 != 65279 && iCodePointAt2 != 173) {
                        if (iCodePointAt2 == 2384) {
                            sb4.append(' ');
                            sb4.append(d);
                            sb4.append(' ');
                        } else {
                            if (iCodePointAt2 != 39 && iCodePointAt2 != 8217) {
                                if (iCodePointAt2 != 8216 && iCodePointAt2 != 700) {
                                    type = Character.getType(iCodePointAt2);
                                    if (type == 6 && type != 8 && type != 7) {
                                        sb4.append(' ');
                                    }
                                }
                            }
                            if (i6 <= 0 || !c(string2.charAt(i6 - 1)) || iCharCount2 >= string2.length() || !c(string2.charAt(iCharCount2))) {
                                type = Character.getType(iCodePointAt2);
                                if (type == 6) {
                                }
                            }
                        }
                    }
                    i6 = iCharCount2;
                }
            }
            i6 = iCharCount2;
        }
        String strA2 = a(sb4.toString());
        for (int i7 = 0; i7 < strA2.length(); i7++) {
            char cCharAt5 = strA2.charAt(i7);
            if (c(cCharAt5) && ((2309 <= cCharAt5 && cCharAt5 < 2362) || (2392 <= cCharAt5 && cCharAt5 < 2401))) {
                arrayList.add(new C5351js1((String) c5766lQ2.O, strA2));
                return;
            }
        }
    }
}
