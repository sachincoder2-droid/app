package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: tn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8011tn2 extends AbstractC7743sn2 {
    public static boolean l(String str, String str2, boolean z) {
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static boolean n(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equalsIgnoreCase(str2);
    }

    public static boolean o(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable zb0 = new ZB0(0, charSequence.length() - 1, 1);
        if ((zb0 instanceof Collection) && ((Collection) zb0).isEmpty()) {
            return true;
        }
        Iterator it = zb0.iterator();
        while (it.hasNext()) {
            if (!Qg3.j(charSequence.charAt(((TB0) it).a()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(int i, int i2, int i3, String str, String str2, boolean z) {
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String q(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i);
            YB0 yb0D = new ZB0(1, i, 1).iterator();
            while (yb0D.Q) {
                yb0D.a();
                sb.append((CharSequence) str);
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = cCharAt;
        }
        return new String(cArr);
    }

    public static String r(String str, String str2, String str3, boolean z) {
        int i = 0;
        int I = AbstractC5868ln2.I(0, str, str2, z);
        if (I < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, I);
            sb.append(str3);
            i = I + length;
            if (I >= str.length()) {
                break;
            }
            I = AbstractC5868ln2.I(I + i2, str, str2, z);
        } while (I > 0);
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static String s(String str, char c, char c2) {
        return str.replace(c, c2);
    }

    public static String t(String str, String str2, String str3) {
        int iL = AbstractC5868ln2.L(str, str2, 0, false, 2);
        return iL < 0 ? str : AbstractC5868ln2.a0(str, iL, str2.length() + iL, str3).toString();
    }

    public static boolean u(String str, String str2, boolean z) {
        return !z ? str.startsWith(str2) : p(0, 0, str2.length(), str, str2, z);
    }
}
