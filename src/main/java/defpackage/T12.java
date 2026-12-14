package defpackage;

import android.icu.text.Transliterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class T12 {
    public static final Set a = B52.i(1610, 1740, 1609);
    public static final Set b = B52.i(1575, 1570, 1571, 1573);
    public static final Map c = PU0.g(new C5911ly1((char) 1569, ""), new C5911ly1((char) 1570, "aa"), new C5911ly1((char) 1571, "a"), new C5911ly1((char) 1572, "o"), new C5911ly1((char) 1573, "i"), new C5911ly1((char) 1574, "i"), new C5911ly1((char) 1575, "a"), new C5911ly1((char) 1576, "b"), new C5911ly1((char) 1577, "a"), new C5911ly1((char) 1578, "t"), new C5911ly1((char) 1579, "s"), new C5911ly1((char) 1580, "j"), new C5911ly1((char) 1581, "h"), new C5911ly1((char) 1582, "kh"), new C5911ly1((char) 1583, "d"), new C5911ly1((char) 1584, "z"), new C5911ly1((char) 1585, "r"), new C5911ly1((char) 1586, "z"), new C5911ly1((char) 1587, "s"), new C5911ly1((char) 1588, "sh"), new C5911ly1((char) 1589, "s"), new C5911ly1((char) 1590, "z"), new C5911ly1((char) 1591, "t"), new C5911ly1((char) 1592, "z"), new C5911ly1((char) 1593, ""), new C5911ly1((char) 1594, "gh"), new C5911ly1((char) 1601, "f"), new C5911ly1((char) 1602, "k"), new C5911ly1((char) 1603, "k"), new C5911ly1((char) 1604, "l"), new C5911ly1((char) 1605, "m"), new C5911ly1((char) 1606, "n"), new C5911ly1((char) 1607, "h"), new C5911ly1((char) 1657, "t"), new C5911ly1((char) 1662, "p"), new C5911ly1((char) 1670, "ch"), new C5911ly1((char) 1672, "d"), new C5911ly1((char) 1681, "r"), new C5911ly1((char) 1688, "zh"), new C5911ly1((char) 1705, "k"), new C5911ly1((char) 1711, "g"), new C5911ly1((char) 1722, "n"), new C5911ly1((char) 1726, "h"), new C5911ly1((char) 1728, "a"), new C5911ly1((char) 1730, "a"), new C5911ly1((char) 1731, "t"), new C5911ly1((char) 1746, "e"), new C5911ly1((char) 1747, "e"), new C5911ly1((char) 1614, "a"), new C5911ly1((char) 1616, "i"), new C5911ly1((char) 1615, "u"), new C5911ly1((char) 1648, "a"), new C5911ly1((char) 1611, ""), new C5911ly1((char) 1612, ""), new C5911ly1((char) 1613, ""), new C5911ly1((char) 1617, ""), new C5911ly1((char) 1618, ""), new C5911ly1((char) 1619, ""), new C5911ly1((char) 1620, ""), new C5911ly1((char) 1621, ""), new C5911ly1((char) 1600, ""), new C5911ly1((char) 1548, " "), new C5911ly1((char) 1563, " "), new C5911ly1((char) 1567, " "), new C5911ly1((char) 1748, " "));

    public static String a(String str) {
        if (str.length() < 2) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        for (int i = 0; i < lowerCase.length(); i++) {
            char cCharAt = lowerCase.charAt(i);
            if (cCharAt >= 128 && Character.isLetter(cCharAt)) {
                return lowerCase;
            }
        }
        StringBuilder sb = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt2 = lowerCase.charAt(i2);
            if (('a' <= cCharAt2 && cCharAt2 < '{') || ('0' <= cCharAt2 && cCharAt2 < ':')) {
                sb.append(cCharAt2);
            }
        }
        if (sb.length() == 0) {
            return "";
        }
        for (int i3 = 0; i3 < sb.length(); i3++) {
            char cCharAt3 = sb.charAt(i3);
            if ('0' > cCharAt3 || cCharAt3 >= ':') {
                String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(sb.toString(), "ph", "f", false), "w", "v", false), "z", "j", false), "q", "k", false), "ck", "k", false), "x", "ks", false), "chh", "C", false), "ch", "C", false);
                StringBuilder sb2 = new StringBuilder(strR.length());
                int length2 = strR.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    char cCharAt4 = strR.charAt(i4);
                    if (cCharAt4 == 'c') {
                        int i5 = i4 + 1;
                        char cCharAt5 = i5 < strR.length() ? strR.charAt(i5) : ' ';
                        sb2.append((cCharAt5 == 'e' || cCharAt5 == 'i' || cCharAt5 == 'y') ? 's' : 'k');
                    } else {
                        sb2.append(cCharAt4);
                    }
                }
                String strR2 = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(sb2.toString(), "C", "ch", false), "sh", "s", false), "ee", "i", false), "ii", "i", false), "oo", "u", false), "uu", "u", false), "aa", "a", false);
                if (strR2.length() >= 2 && strR2.charAt(strR2.length() - 1) == 'y' && !e(strR2.charAt(strR2.length() - 2))) {
                    strR2 = AbstractC5868ln2.B(1, strR2).concat("i");
                }
                String strA = a(strR2);
                return (strA.length() > 2 && strA.charAt(strA.length() - 1) == 'h' && e(strA.charAt(strA.length() - 2))) ? AbstractC5868ln2.B(1, strA) : strA;
            }
        }
        return sb.toString();
    }

    public static String c(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
                StringBuilder sb = new StringBuilder(strNormalize.length());
                int length = strNormalize.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char cCharAt = strNormalize.charAt(i2);
                    if (Character.getType(cCharAt) != 6 || cCharAt >= 880) {
                        sb.append(cCharAt);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static boolean d(char c2) {
        return (1536 <= c2 && c2 < 1792) || (1872 <= c2 && c2 < 1920);
    }

    public static boolean e(char c2) {
        return c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u';
    }

    public static boolean f(Character ch) {
        return ch != null && (b.contains(ch) || ch.charValue() == 1608 || a.contains(ch) || ch.charValue() == 1746);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    public static String g(String str, D12 d12) {
        Object nu1;
        Object nu2;
        Character chValueOf;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        for (int i = 0; i < lowerCase.length(); i++) {
            if (lowerCase.charAt(i) >= 128) {
                String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFC);
                for (int i2 = 0; i2 < strNormalize.length(); i2++) {
                    char cCharAt = strNormalize.charAt(i2);
                    if (2304 <= cCharAt && cCharAt < 3456) {
                        strNormalize = AbstractC6392nk2.i(strNormalize);
                        break;
                    }
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= strNormalize.length()) {
                        break;
                    }
                    if (d(strNormalize.charAt(i3))) {
                        StringBuilder sb = new StringBuilder(strNormalize.length() + 8);
                        int length = strNormalize.length();
                        int i4 = 0;
                        while (i4 < length) {
                            char cCharAt2 = strNormalize.charAt(i4);
                            if (i4 > 0) {
                                int i5 = i4 - 1;
                                if (d(strNormalize.charAt(i5))) {
                                    chValueOf = Character.valueOf(strNormalize.charAt(i5));
                                } else {
                                    chValueOf = null;
                                }
                            } else {
                                chValueOf = null;
                            }
                            i4++;
                            Character chValueOf2 = (i4 >= strNormalize.length() || !d(strNormalize.charAt(i4))) ? null : Character.valueOf(strNormalize.charAt(i4));
                            if (1632 <= cCharAt2 && cCharAt2 < 1642) {
                                sb.append((char) (cCharAt2 - 1584));
                            } else if (1776 <= cCharAt2 && cCharAt2 < 1786) {
                                sb.append((char) (cCharAt2 - 1728));
                            } else if (cCharAt2 == 1608) {
                                sb.append((chValueOf == null || f(chValueOf) || f(chValueOf2)) ? "v" : "o");
                            } else if (a.contains(Character.valueOf(cCharAt2))) {
                                sb.append((chValueOf == null || (chValueOf2 != null && (b.contains(chValueOf2) || chValueOf2.charValue() == 1608))) ? "y" : "i");
                            } else if (cCharAt2 == 1729) {
                                sb.append((chValueOf2 != null || chValueOf == null) ? "h" : "a");
                            } else {
                                String str2 = (String) c.get(Character.valueOf(cCharAt2));
                                if (str2 != null) {
                                    sb.append(str2);
                                } else if (!d(cCharAt2)) {
                                    sb.append(cCharAt2);
                                }
                            }
                        }
                        strNormalize = sb.toString();
                        break;
                    }
                    i3++;
                }
                String strC = c(strNormalize);
                if (d12 == null) {
                    return strC;
                }
                for (int i6 = 0; i6 < strC.length(); i6++) {
                    char cCharAt3 = strC.charAt(i6);
                    if (Character.isLetter(cCharAt3) && cCharAt3 >= 592) {
                        try {
                            Transliterator transliterator = d12.a;
                            try {
                                synchronized (transliterator) {
                                    nu2 = transliterator.transliterate(strC);
                                }
                            } catch (Throwable th) {
                                nu2 = new NU1(th);
                            }
                            if (nu2 instanceof NU1) {
                                nu2 = null;
                            }
                            nu1 = (String) nu2;
                        } catch (Throwable th2) {
                            nu1 = new NU1(th2);
                        }
                        String str3 = (String) (nu1 instanceof NU1 ? null : nu1);
                        return str3 != null ? c(str3.toLowerCase(Locale.ROOT)) : strC;
                    }
                }
                return strC;
            }
        }
        return lowerCase;
    }

    public static String h(String str) {
        if (str.length() == 0) {
            return "";
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                return "";
            }
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(str.charAt(0));
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (!e(str.charAt(i2)) && str.charAt(i2) != 'y') {
                sb.append(str.charAt(i2));
            }
        }
        return a(sb.toString());
    }

    public static ArrayList i(String str, D12 d12) {
        C5911ly1 c5911ly1;
        ArrayList<String> arrayListK = k(g(str, d12));
        ArrayList arrayList = new ArrayList();
        for (String str2 : arrayListK) {
            String strB = b(str2);
            if (strB.length() == 0) {
                c5911ly1 = null;
            } else {
                StringBuilder sb = new StringBuilder(str2.length());
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = lowerCase.charAt(i);
                    if (Character.isLetterOrDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                c5911ly1 = new C5911ly1(strB, sb.toString());
            }
            if (c5911ly1 != null) {
                arrayList.add(c5911ly1);
            }
        }
        return arrayList;
    }

    public static ArrayList j(String str, D12 d12) {
        ArrayList arrayListK = k(g(str, d12));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListK, 10));
        Iterator it = arrayListK.iterator();
        while (it.hasNext()) {
            arrayList.add(b((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static ArrayList k(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            switch (Character.getType(iCodePointAt)) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    sb.appendCodePoint(iCodePointAt);
                    break;
                default:
                    if (sb.length() > 0) {
                        AbstractC3708dj.q(sb, arrayList, 0);
                    }
                    break;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
