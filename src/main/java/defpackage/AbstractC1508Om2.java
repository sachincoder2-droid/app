package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Om2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1508Om2 {
    public static final List a = AbstractC6820pM.i("unverified", "needs_permission", "blocked_by_os", "not_found", "needs_input", "ambiguous", "nothing_to_do", "error");

    public static String a(List list) {
        Object next;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String str = "error";
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            if (str2 != null) {
                str = str2;
            }
            arrayList.add(str);
        }
        Iterator it2 = a.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!arrayList.contains((String) next));
        String str3 = (String) next;
        if (str3 != null) {
            return str3;
        }
        String str4 = (String) AbstractC6552oM.K(arrayList);
        return str4 == null ? "error" : str4;
    }
}
