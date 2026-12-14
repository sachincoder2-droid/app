package defpackage;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class UT2 {
    public static final List a = AbstractC6820pM.i("my status", "status", "add to status", "add to my status", "mera status", "my update", "मेरा स्टेटस", "स्टेटस");

    public static boolean a(String str) {
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (AbstractC8011tn2.u(lowerCase, "status", false) || AbstractC8011tn2.u(lowerCase, "my status", false) || AbstractC8011tn2.u(lowerCase, "mera status", false)) {
            return !AbstractC5868ln2.y(lowerCase, ',');
        }
        return false;
    }

    public static boolean b(String str) {
        String string;
        if (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) {
            return false;
        }
        return a.contains(string.toLowerCase(Locale.ROOT));
    }
}
