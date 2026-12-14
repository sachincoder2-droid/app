package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: ci0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3436ci0 {
    public static final Set a = B52.i("get_current_time", "go_to_sleep", "find_tool", "search_web", "set_user_name");
    public static final Set b = Collections.singleton("nearby_send");
    public static volatile Set c = V50.O;

    public static boolean a(String str) {
        return CC2.a.contains(str) || a.contains(str) || b.contains(str) || c.contains(str);
    }

    public static Set b(List list) {
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.s0((String) it.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            if (str.length() > 0 && str.length() <= 48) {
                int i = 0;
                while (true) {
                    if (i >= str.length()) {
                        arrayList2.add(obj);
                        break;
                    }
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '_' && (('a' > cCharAt || cCharAt >= '{') && ('0' > cCharAt || cCharAt >= ':'))) {
                        break;
                    }
                    i++;
                }
            }
        }
        return AbstractC6552oM.t0(arrayList2);
    }
}
