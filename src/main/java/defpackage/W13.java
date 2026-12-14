package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class W13 extends AbstractSet {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4326g23 P;

    public /* synthetic */ W13(C4326g23 c4326g23, int i) {
        this.O = i;
        this.P = c4326g23;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.O) {
            case 0:
                this.P.clear();
                break;
            default:
                this.P.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                C4326g23 c4326g23 = this.P;
                Map mapD = c4326g23.d();
                if (mapD != null) {
                    return mapD.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int i = c4326g23.i(entry.getKey());
                    if (i != -1 && Yg3.d(c4326g23.c()[i], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.P.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                C4326g23 c4326g23 = this.P;
                Map mapD = c4326g23.d();
                return mapD != null ? mapD.entrySet().iterator() : new J13(c4326g23, 1);
            default:
                C4326g23 c4326g24 = this.P;
                Map mapD2 = c4326g24.d();
                return mapD2 != null ? mapD2.keySet().iterator() : new J13(c4326g24, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.O) {
            case 0:
                C4326g23 c4326g23 = this.P;
                Map mapD = c4326g23.d();
                if (mapD != null) {
                    return mapD.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!c4326g23.f()) {
                        int iH = c4326g23.h();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = c4326g23.O;
                        Objects.requireNonNull(obj2);
                        int iJ = AbstractC3167bh3.j(key, value, iH, obj2, c4326g23.a(), c4326g23.b(), c4326g23.c());
                        if (iJ != -1) {
                            c4326g23.e(iJ, iH);
                            c4326g23.T--;
                            c4326g23.S += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                C4326g23 c4326g24 = this.P;
                Map mapD2 = c4326g24.d();
                if (mapD2 != null) {
                    return mapD2.keySet().remove(obj);
                }
                return c4326g24.k(obj) != C4326g23.X;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.O) {
            case 0:
                break;
        }
        return this.P.size();
    }
}
