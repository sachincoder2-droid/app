package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: f22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4057f22 {
    public static final List a = AbstractC6820pM.i("search", "खोज", "सर्च", "शोध", "অনুসন্ধান", "খুঁজ", "সার্চ", "تلاش");
    public static final List b = AbstractC6820pM.i("voice", "mic", "speak", "clear", "close", "cancel", "back", "history", "recent", "वॉइस", "बोलकर", "ভয়েস");
    public static final List c = AbstractC6820pM.i("voice", "mic", "close", "clear", "back", "cancel", "history", "result", "suggest", "filter");

    public static boolean a(String str) {
        String strC = GH0.c(str);
        if (strC.length() == 0 || strC.length() > 40) {
            return false;
        }
        List<String> listD0 = AbstractC5868ln2.d0(strC, new char[]{' '}, 0, 6);
        if (!listD0.isEmpty()) {
            for (String str2 : listD0) {
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC8011tn2.u(str2, (String) it.next(), false)) {
                            return false;
                        }
                    }
                }
            }
        }
        if (AbstractC8011tn2.u((String) listD0.get(0), "search", false)) {
            return true;
        }
        if (!listD0.isEmpty()) {
            for (String str3 : listD0) {
                List listD = AbstractC6552oM.D(a, 1);
                if (!listD.isEmpty()) {
                    Iterator it2 = listD.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC8011tn2.u(str3, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
