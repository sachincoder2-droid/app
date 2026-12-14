package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ci, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0242Ci extends C0629Ga2 implements Map {
    public C9059xi R;
    public C9595zi S;
    public C0138Bi T;

    @Override // java.util.Map
    public final Set entrySet() {
        C9059xi c9059xi = this.R;
        if (c9059xi != null) {
            return c9059xi;
        }
        C9059xi c9059xi2 = new C9059xi(this, 0);
        this.R = c9059xi2;
        return c9059xi2;
    }

    public final boolean j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean k(Collection collection) {
        int i = this.Q;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.Q;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C9595zi c9595zi = this.S;
        if (c9595zi != null) {
            return c9595zi;
        }
        C9595zi c9595zi2 = new C9595zi(this);
        this.S = c9595zi2;
        return c9595zi2;
    }

    public final boolean l(Collection collection) {
        int i = this.Q;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(e(i2))) {
                f(i2);
            }
        }
        return i != this.Q;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.Q;
        int i = this.Q;
        int[] iArr = this.O;
        if (iArr.length < size) {
            this.O = Arrays.copyOf(iArr, size);
            this.P = Arrays.copyOf(this.P, size * 2);
        }
        if (this.Q != i) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C0138Bi c0138Bi = this.T;
        if (c0138Bi != null) {
            return c0138Bi;
        }
        C0138Bi c0138Bi2 = new C0138Bi(this);
        this.T = c0138Bi2;
        return c0138Bi2;
    }
}
