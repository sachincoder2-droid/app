package defpackage;

import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: uI1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8145uI1 {
    public static final LQ1 a = new LQ1("(₹|rs\\.?|inr|\\$|usd)\\s*[0-9][0-9.,]*( ?(inr|usd))?");

    public static EnumC7877tI1 a(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return null;
        }
        if (lowerCase.equals("install") || AbstractC8011tn2.u(lowerCase, "इंस्टॉल", false)) {
            return EnumC7877tI1.O;
        }
        if (lowerCase.equals("update") || AbstractC8011tn2.u(lowerCase, "अपडेट", false)) {
            return EnumC7877tI1.P;
        }
        if (lowerCase.equals("open") || AbstractC8011tn2.u(lowerCase, "खोलें", false)) {
            return EnumC7877tI1.Q;
        }
        if (lowerCase.equals("uninstall")) {
            return EnumC7877tI1.R;
        }
        if (lowerCase.equals("cancel")) {
            return EnumC7877tI1.S;
        }
        if (a.e(lowerCase)) {
            return EnumC7877tI1.T;
        }
        return null;
    }

    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        return AbstractC5868ln2.s0(Pattern.compile("[^\\p{L}\\p{N}]+").matcher(str.toLowerCase(Locale.ROOT)).replaceAll(" ")).toString();
    }

    public static boolean c(String str, String str2) {
        String strB = b(str);
        String strB2 = b(str2);
        if (strB2.length() == 0) {
            return false;
        }
        if (AbstractC8011tn2.u(strB, strB2, false) || AbstractC5868ln2.x(strB, " ".concat(strB2), false) || AbstractC5868ln2.x(strB, strB2, false)) {
            return true;
        }
        String strR = AbstractC8011tn2.r(strB2, " ", "", false);
        return strR.length() >= 5 && AbstractC5868ln2.x(AbstractC8011tn2.r(strB, " ", "", false), strR, false);
    }
}
