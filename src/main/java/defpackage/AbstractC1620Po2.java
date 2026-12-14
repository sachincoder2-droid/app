package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Po2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1620Po2 {
    public static final Set a = B52.i('#', '*', '_', '`', '>', '-', ' ', '\t');
    public static final Set b = B52.i('*', '_', '`');
    public static final Set c = B52.i('-', 8211, 8212, '~');
    public static final Set d = B52.i("no", "n", "nahi", "nahin", "nope", "false");
    public static final List e = AbstractC6820pM.i("", " (auto-reply)", " (auto reply)", ", auto-reply", " ai", " assistant", " ai assistant");
    public static final Set f = B52.i("(auto-reply)", "(auto reply)", "auto-reply", "maya (auto-reply)");
    public static final List g = AbstractC6820pM.i("https://", "http://", "www.");
    public static final char[] h = {' ', '\n', '\t', '\r', ',', ';', '(', ')', '\"', '<', '>', '[', ']', '|'};
    public static final Set i = B52.i('.', '!', '?', ':', '\'', '*', '_', '`', '~');
    public static final Set j = B52.i("com", "in", "online", "cloud", "org", "net", "me", "io", "app", "ai", "dev", "link", "site", "store", "shop", "xyz", "info", "gg", "be", "ly", "tv", "uk", "co", "biz", "tech", "club", "website", "cc", "page", "live");

    public static String a(String str) {
        int length = str.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            char cCharAt = str.charAt(!z ? i2 : length);
            boolean z2 = b.contains(Character.valueOf(cCharAt)) || cCharAt == ' ' || cCharAt == '\t';
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i2, length + 1).toString();
    }

    public static String b(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if ('a' > cCharAt || cCharAt >= '{') {
                return lowerCase.substring(0, i2);
            }
        }
        return lowerCase;
    }

    public static C3736dq0 c(String str) {
        Set set;
        CharSequence charSequenceSubSequence;
        String string = AbstractC5868ln2.s0(str).toString();
        int length = string.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            if (!a.contains(Character.valueOf(string.charAt(i2)))) {
                break;
            }
            i2++;
        }
        C3736dq0 c3736dq0 = null;
        if (i2 < 0) {
            return null;
        }
        String strSubstring = string.substring(0, i2);
        StringBuilder sb = new StringBuilder();
        int length2 = strSubstring.length();
        int i3 = 0;
        while (true) {
            set = b;
            if (i3 >= length2) {
                break;
            }
            char cCharAt = strSubstring.charAt(i3);
            if (set.contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
            }
            i3++;
        }
        String string2 = sb.toString();
        String strSubstring2 = string.substring(i2);
        int[] iArrD = AbstractC0094Ax.D(4);
        int length3 = iArrD.length;
        int i4 = 0;
        while (i4 < length3) {
            int i5 = iArrD[i4];
            if (AbstractC8011tn2.u(strSubstring2, AbstractC9355yo2.c(i5), true)) {
                String strSubstring3 = strSubstring2.substring(AbstractC9355yo2.c(i5).length());
                int length4 = strSubstring3.length();
                int i6 = 0;
                while (true) {
                    if (i6 >= length4) {
                        charSequenceSubSequence = "";
                        break;
                    }
                    char cCharAt2 = strSubstring3.charAt(i6);
                    if (!set.contains(Character.valueOf(cCharAt2)) && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        charSequenceSubSequence = strSubstring3.subSequence(i6, strSubstring3.length());
                        break;
                    }
                    i6++;
                }
                String string3 = charSequenceSubSequence.toString();
                if (string3.length() != 0 && (string3.charAt(0) == ':' || string3.charAt(0) == 65306)) {
                    String strX0 = AbstractC5868ln2.x0(string3.substring(1), ' ', '\t');
                    if (string2.length() > 0 && AbstractC8011tn2.u(strX0, string2, false)) {
                        strX0 = strX0.substring(string2.length());
                    }
                    return new C3736dq0(i5, AbstractC5868ln2.s0(strX0).toString());
                }
            }
            i4++;
            c3736dq0 = null;
        }
        return c3736dq0;
    }

    public static boolean d(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (!AbstractC8011tn2.u(string, "```", false)) {
            return false;
        }
        String strSubstring = string.substring(3);
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            if (!Character.isLetterOrDigit(strSubstring.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static String e(String str) {
        List listD0 = AbstractC5868ln2.d0(str.toLowerCase(Locale.ROOT), new char[]{' ', '\n', '\t', '\r'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }

    public static String f(String str) {
        Iterator it = g.iterator();
        while (it.hasNext()) {
            str = AbstractC8011tn2.r(str, (String) it.next(), "", true);
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    public static String g(String str, String str2, String str3) {
        String strR;
        boolean z;
        int iL;
        String string = AbstractC5868ln2.s0(str).toString();
        while (true) {
            String string2 = string;
            for (String str4 : AbstractC6820pM.i(AbstractC5868ln2.s0(str2).toString(), "- Maya (auto-reply)")) {
                if (str4.length() >= 4 && (iL = AbstractC5868ln2.L(string2, str4, 0, true, 2)) >= 0) {
                    string2 = AbstractC5868ln2.s0(string2.substring(0, iL).concat(string2.substring(str4.length() + iL))).toString();
                }
            }
            String string3 = AbstractC5868ln2.s0(AbstractC5868ln2.j0(string2, '\n', string2)).toString();
            if (string3.length() != 0 && string3.length() <= 48) {
                Character chValueOf = Character.valueOf(string3.charAt(0));
                Set set = c;
                boolean zContains = set.contains(chValueOf);
                int length = string3.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    char cCharAt = string3.charAt(!z2 ? i2 : length);
                    if (set.contains(Character.valueOf(cCharAt))) {
                        z = true;
                    } else if (b.contains(Character.valueOf(cCharAt)) || cCharAt == ' ') {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z2) {
                        if (!z) {
                            break;
                        }
                        length--;
                    } else if (z) {
                        i2++;
                    } else {
                        z2 = true;
                    }
                }
                String string4 = string3.subSequence(i2, length + 1).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = string4.toLowerCase(locale);
                if (!f.contains(lowerCase)) {
                    if (zContains) {
                        Set setI = B52.i("maya", AbstractC5868ln2.s0(str3).toString().toLowerCase(locale));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : setI) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str5 = (String) it.next();
                                    List list = e;
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        Iterator it2 = list.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                if (lowerCase.equals(str5 + ((String) it2.next()))) {
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    strR = string2;
                }
                strR = AbstractC5868ln2.y(string2, '\n') ? AbstractC5868ln2.s0(AbstractC5868ln2.n0(string2, '\n', string2)).toString() : "";
            } else {
                strR = string2;
            }
            if (AbstractC2894ag3.b(strR, string)) {
                break;
            }
            string = strR;
        }
        while (AbstractC5868ln2.x(strR, "\n\n\n", false)) {
            strR = AbstractC8011tn2.r(strR, "\n\n\n", "\n\n", false);
        }
        return AbstractC5868ln2.s0(strR).toString();
    }
}
