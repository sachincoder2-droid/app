package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class LA1 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final KA1 a(String str) {
        Object next;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((KA1) next).g, str)) {
                return (KA1) next;
            }
        }
        next = null;
        return (KA1) next;
    }

    public final boolean b(long j, InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        LinkedHashMap linkedHashMap = this.a;
        KA1 ka1 = (KA1) linkedHashMap.get(str);
        if (ka1 == null) {
            return false;
        }
        linkedHashMap.put(str, KA1.a((KA1) interfaceC0139Bi0.k(ka1), 0L, null, null, 0, 0L, null, null, null, null, null, null, j, false, false, false, false, 8126463));
        return true;
    }
}
