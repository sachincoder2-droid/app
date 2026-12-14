package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class MV1 {
    public static final Set a = B52.i("news", "question", "reminder", "job_done", "call_back", "customer");
    public static final Set b = B52.i("maya", "friday", "jarvis", "venom", "ultron");

    public static String a(String str, Set set) {
        String string;
        String str2 = null;
        if (str != null && (string = AbstractC5868ln2.s0(str).toString()) != null) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            if (set.contains(lowerCase)) {
                str2 = lowerCase;
            }
        }
        return str2 == null ? "" : str2;
    }
}
