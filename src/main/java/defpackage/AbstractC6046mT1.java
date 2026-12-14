package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: mT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6046mT1 {
    public static final LQ1 a = new LQ1("\\s*\\(\\d+\\s+[^)]*\\)\\s*$");
    public static final LQ1 b = new LQ1("[^\\p{L}\\p{M}\\p{N}]+");

    public static String a(String str) {
        List listH = b.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            String str2 = (String) obj;
            for (int i = 0; i < str2.length(); i++) {
                if (Character.isLetterOrDigit(str2.charAt(i))) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
    }
}
