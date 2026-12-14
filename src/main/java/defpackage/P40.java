package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class P40 {
    public static final Set a = B52.i("hi", "en", "bn", "ur", "ne", "mr", "ta", "te", "gu", "kn", "ml", "pa", "fa");

    static {
        B52.i("quota_exceeded", "payment_required", "insufficient_credits", "credits_exhausted", "detected_unusual_activity");
        B52.i("invalid_api_key", "missing_permissions", "needs_authorization", "unauthorized");
    }

    public static String a(String str, String str2) {
        if (PH0.a.contains(str)) {
            return "hi";
        }
        String strL0 = AbstractC5868ln2.l0(str, '_', str);
        Locale locale = Locale.ROOT;
        String lowerCase = strL0.toLowerCase(locale);
        Set set = a;
        if (set.contains(lowerCase)) {
            return lowerCase;
        }
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase2 = AbstractC5868ln2.l0(str2, '-', str2).toLowerCase(locale);
        return set.contains(lowerCase2) ? lowerCase2 : "";
    }
}
