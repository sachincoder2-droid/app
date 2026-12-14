package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: e13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3785e13 extends AbstractMap {
    public transient C2715a13 O;
    public transient C3523d23 P;
    public final transient Map Q;
    public final /* synthetic */ F13 R;

    public C3785e13(F13 f13, Map map) {
        this.R = f13;
        this.Q = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C7802t13 get(Object obj) {
        Object obj2;
        Map map = this.Q;
        map.getClass();
        try {
            obj2 = map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        if (collection == null) {
            return null;
        }
        F13 f13 = this.R;
        f13.getClass();
        List list = (List) collection;
        return list instanceof RandomAccess ? new C5123j13(f13, obj, list, null) : new C7802t13(f13, obj, list, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        F13 f13 = this.R;
        Map map = f13.Q;
        Map map2 = this.Q;
        if (map2 == map) {
            f13.d();
            return;
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Collection collection = (Collection) entry.getValue();
            Object key = entry.getKey();
            new C7004q23(key, f13.c(key, (Collection) entry.getValue()));
            Zg3.g("no calls to next() since the last call to remove()", collection != null);
            it.remove();
            f13.R -= collection.size();
            collection.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map map = this.Q;
        map.getClass();
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C2715a13 c2715a13 = this.O;
        if (c2715a13 != null) {
            return c2715a13;
        }
        C2715a13 c2715a14 = new C2715a13(this);
        this.O = c2715a14;
        return c2715a14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.Q.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.Q.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.R.b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.Q.remove(obj);
        if (collection == null) {
            return null;
        }
        F13 f13 = this.R;
        f13.getClass();
        ArrayList arrayList = new ArrayList(3);
        arrayList.addAll(collection);
        f13.R -= collection.size();
        collection.clear();
        return arrayList;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Q.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.Q.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C3523d23 c3523d23 = this.P;
        if (c3523d23 != null) {
            return c3523d23;
        }
        C3523d23 c3523d24 = new C3523d23(this);
        this.P = c3523d24;
        return c3523d24;
    }
}
