package defpackage;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: Hv2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0817Hv2 {
    public static final LQ1 a = new LQ1("^[a-z0-9][a-z0-9!#$&^_.+-]{0,63}/[a-z0-9][a-z0-9!#$&^_.+-]{0,63}$");
    public static final Set b = B52.i("apk", "apks", "xapk", "apkm", "aab", "apex");
    public static final Set c = B52.i("application/vnd.android.package-archive", "application/vnd.apkm", "application/x-apks", "application/xapk-package-archive", "application/vnd.android.aab");

    public static String a(String str) {
        Object nu1;
        try {
            nu1 = Normalizer.normalize(str, Normalizer.Form.NFC);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = str;
        if (!(nu1 instanceof NU1)) {
            obj = nu1;
        }
        String str2 = (String) obj;
        StringBuilder sb = new StringBuilder(str2.length());
        int iCharCount = 0;
        boolean z = false;
        while (iCharCount < str2.length()) {
            int iCodePointAt = str2.codePointAt(iCharCount);
            iCharCount += Character.charCount(iCodePointAt);
            if (!Character.isWhitespace(iCodePointAt) && !Character.isSpaceChar(iCodePointAt)) {
                if (iCodePointAt >= 32 && (127 > iCodePointAt || iCodePointAt >= 160)) {
                    int type = Character.getType(iCodePointAt);
                    if (type != 0 && type != 18 && type != 19) {
                        switch (type) {
                            case TYPE_UINT32_VALUE:
                            case TYPE_ENUM_VALUE:
                            case TYPE_SFIXED32_VALUE:
                            case 16:
                                break;
                            default:
                                if (z && sb.length() > 0) {
                                    sb.append(' ');
                                }
                                sb.appendCodePoint(iCodePointAt);
                                z = false;
                                break;
                        }
                    }
                }
            } else {
                z = true;
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        return AbstractC5868ln2.s0(h(40, a(str))).toString();
    }

    public static String c(String str) {
        if (str == null) {
            str = "";
        }
        String strA = a(str);
        String strJ0 = AbstractC5868ln2.j0(strA, '/', strA);
        String strJ1 = AbstractC5868ln2.j0(strJ0, '\\', strJ0);
        StringBuilder sb = new StringBuilder(strJ1.length());
        int length = strJ1.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strJ1.charAt(i);
            if (AbstractC5868ln2.y("\"*:<>?|", cCharAt)) {
                cCharAt = '_';
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        while (AbstractC5868ln2.x(string, "..", false)) {
            string = AbstractC8011tn2.r(string, "..", ".", false);
        }
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.x0(string, '.', ' '), '.', ' ');
        if (strV0.length() == 0) {
            return "file";
        }
        if (strV0.codePointCount(0, strV0.length()) <= 120) {
            return strV0;
        }
        C5911ly1 c5911ly1G = g(strV0);
        String str2 = (String) c5911ly1G.O;
        String str3 = (String) c5911ly1G.P;
        String strV1 = (str3.length() <= 0 || str3.length() > 16) ? AbstractC5868ln2.v0(h(120, strV0), '.', ' ') : AbstractC3708dj.j(AbstractC5868ln2.v0(h(120 - str3.length(), str2), '.', ' '), str3);
        return (strV1.length() == 0 || AbstractC8011tn2.u(strV1, ".", false)) ? "file".concat(strV1) : strV1;
    }

    public static boolean d(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String strX = AbstractC5868ln2.X(".", (String) g(str).P);
        Locale locale = Locale.ROOT;
        String lowerCase = strX.toLowerCase(locale);
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase2 = AbstractC5868ln2.s0(str2).toString().toLowerCase(locale);
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.l0(lowerCase2, ';', lowerCase2)).toString();
        return b.contains(lowerCase) || c.contains(string) || AbstractC5868ln2.x(string, "android.package", false);
    }

    public static String e(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.l0(lowerCase, ';', lowerCase)).toString();
        int length = string.length();
        return (3 > length || length >= 101 || !a.e(string)) ? "application/octet-stream" : string;
    }

    public static String f(long j) {
        long jC = AbstractC9316yf3.c(j, 0L);
        if (jC < 1024) {
            return AbstractC1329Mu.f(jC, " B");
        }
        String[] strArr = {"KB", "MB", "GB", "TB"};
        double d = jC / 1024.0d;
        int i = 0;
        while (d >= 1024.0d && i < 3) {
            d /= (double) 1024;
            i++;
        }
        return NK.g(d < 10.0d ? String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), " ", strArr[i]);
    }

    public static C5911ly1 g(String str) {
        int iP = AbstractC5868ln2.P(str, '.', 0, 6);
        return (iP <= 0 || iP == str.length() + (-1)) ? new C5911ly1(str, "") : new C5911ly1(str.substring(0, iP), str.substring(iP));
    }

    public static String h(int i, String str) {
        return str.codePointCount(0, str.length()) <= i ? str : str.substring(0, str.offsetByCodePoints(0, i));
    }

    public static String i(String str, HashSet hashSet) {
        if (!hashSet.contains(str.toLowerCase(Locale.ROOT))) {
            return str;
        }
        C5911ly1 c5911ly1G = g(str);
        String str2 = (String) c5911ly1G.O;
        String str3 = (String) c5911ly1G.P;
        for (int i = 1; i < 10000; i++) {
            String strC = AbstractC6079mb1.c(i, " (", ")", str3);
            int length = 120 - strC.length();
            if (length < 1) {
                length = 1;
            }
            String strV0 = AbstractC5868ln2.v0(h(length, str2), '.', ' ');
            if (strV0.length() == 0) {
                strV0 = "file";
            }
            String str4 = ((Object) strV0) + strC;
            if (!hashSet.contains(str4.toLowerCase(Locale.ROOT))) {
                return str4;
            }
        }
        return AbstractC2951au1.f(System.nanoTime(), "file-", str3);
    }
}
