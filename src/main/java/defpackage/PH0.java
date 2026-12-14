package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class PH0 {
    public static final Set a = B52.i("hinglish", "hi", "bho", "bgc", "raj");

    public static String a(String str, OH0 oh0) {
        return (oh0 == null || AbstractC8011tn2.o(str) || AbstractC8011tn2.u(str, "[USER]", false) || AbstractC8011tn2.u(str, "[LANGUAGE REMINDER", false)) ? str : AbstractC7055qD2.k(str, " [Reply only in ", oh0.a(), ".]");
    }

    public static OH0 b(String str, String str2) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0 || string.equalsIgnoreCase("Hinglish") || string.equalsIgnoreCase("Hindi")) {
            return null;
        }
        return new OH0(string, AbstractC5868ln2.s0(str2).toString());
    }
}
