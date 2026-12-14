package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q92 {
    public static final Set a = B52.i("whatsapp", "wa", "whatsup", "watsapp", "whatsaap");
    public static final Set b = B52.i("whatsappbusiness", "wabusiness", "whatsappbiz", "businesswhatsapp", "w4b");

    public static P92 a(String str) {
        String strG = AbstractC2951au1.g("[\\s_.\\-]+", AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT), "");
        if (a.contains(strG)) {
            return new P92(false);
        }
        if (b.contains(strG)) {
            return new P92(true);
        }
        return null;
    }
}
