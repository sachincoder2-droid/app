package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: pM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6822pM1 {
    public static volatile Map a = R50.O;

    public static boolean a(String str) {
        CharSequence charSequence = (CharSequence) a.get(str);
        return !(charSequence == null || charSequence.length() == 0);
    }

    public static boolean b(HashMap map) {
        Set setKeySet = map.keySet();
        List list = AbstractC6554oM1.a;
        if (!setKeySet.containsAll(list)) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CharSequence charSequence = (CharSequence) map.get((String) it.next());
                if (charSequence == null || charSequence.length() == 0) {
                    return false;
                }
            }
        }
        a = PU0.l(map);
        return true;
    }

    public static String c(String str, C5911ly1... c5911ly1Arr) {
        String str2 = (String) a.get(str);
        if (str2 != null) {
            return c5911ly1Arr.length == 0 ? str2 : AbstractC7864tF0.d(new C8006tm1(c5911ly1Arr, 12), str2);
        }
        throw new C8411vI(str);
    }
}
