package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: bk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3179bk1 {
    public final Map a;
    public final LW1 b;

    public C3179bk1(Map map, boolean z) {
        this.a = map;
        this.b = new LW1(z);
    }

    public final Map a() {
        C5911ly1 c5911ly1;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iF = PU0.f(AbstractC7088qM.r(setEntrySet, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                c5911ly1 = new C5911ly1(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                c5911ly1 = new C5911ly1(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(c5911ly1.O, c5911ly1.P);
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public final void b() {
        if (!(!((AtomicBoolean) this.b.P).get())) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.".toString());
        }
    }

    public final Object c(C3066bK1 c3066bK1) {
        Object obj = this.a.get(c3066bK1);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(C3066bK1 c3066bK1) {
        b();
        this.a.remove(c3066bK1);
    }

    public final void e(C3066bK1 c3066bK1, Object obj) {
        b();
        if (obj == null) {
            d(c3066bK1);
            return;
        }
        boolean z = obj instanceof Set;
        Map map = this.a;
        if (z) {
            map.put(c3066bK1, Collections.unmodifiableSet(AbstractC6552oM.t0((Set) obj)));
        } else if (!(obj instanceof byte[])) {
            map.put(c3066bK1, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            map.put(c3066bK1, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final boolean equals(Object obj) {
        boolean zB;
        if (!(obj instanceof C3179bk1)) {
            return false;
        }
        C3179bk1 c3179bk1 = (C3179bk1) obj;
        Map map = c3179bk1.a;
        Map map2 = this.a;
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        Map map3 = c3179bk1.a;
        if (!map3.isEmpty()) {
            for (Map.Entry entry : map3.entrySet()) {
                Object obj2 = map2.get(entry.getKey());
                if (obj2 != null) {
                    Object value = entry.getValue();
                    if (!(value instanceof byte[])) {
                        zB = AbstractC2894ag3.b(value, obj2);
                    } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                        zB = true;
                    } else {
                        zB = false;
                    }
                } else {
                    zB = false;
                }
                if (!zB) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return AbstractC6552oM.Q(this.a.entrySet(), ",\n", "{\n", "\n}", C1371Ne1.j0, 24);
    }

    public /* synthetic */ C3179bk1(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
