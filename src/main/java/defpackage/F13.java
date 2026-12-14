package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class F13 extends D13 implements Serializable {
    public final transient Map Q;
    public transient int R;

    public F13() {
        C4326g23 c4326g23 = new C4326g23();
        if (!c4326g23.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.Q = c4326g23;
    }

    public final C7802t13 c(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new C5123j13(this, obj, list, null) : new C7802t13(this, obj, list, null);
    }

    public final void d() {
        Map map = this.Q;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.R = 0;
    }

    public final boolean e(Object obj, Long l) {
        Map map = this.Q;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(l)) {
                return false;
            }
            this.R++;
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        if (!arrayList.add(l)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.R++;
        map.put(obj, arrayList);
        return true;
    }
}
