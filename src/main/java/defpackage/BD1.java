package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BD1 {
    public static final List a = AbstractC6820pM.i("com.android.systemui:id/key_enter", "id/key_enter");
    public static final List b = AbstractC6820pM.i("enter", "ok", "done", "submit", "confirm", "unlock");

    public static String a(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return "Enter a PIN.";
        }
        for (int i = 0; i < string.length(); i++) {
            if (Character.digit(string.charAt(i), 10) < 0) {
                return "A PIN is digits only.";
            }
        }
        if (string.length() < 4) {
            return "A PIN is at least 4 digits.";
        }
        if (string.length() > 16) {
            return "A PIN is at most 16 digits.";
        }
        return null;
    }
}
