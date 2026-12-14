package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C9059xi extends AbstractSet {
    public final /* synthetic */ int O;
    public final /* synthetic */ Map P;

    public /* synthetic */ C9059xi(Map map, int i) {
        this.O = i;
        this.P = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.O) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((C3681dd2) this.P).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((C3008b63) this.P).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.O) {
            case 1:
                ((C3681dd2) this.P).clear();
                break;
            case 2:
                ((C3008b63) this.P).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.O) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((C3681dd2) this.P).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((C3008b63) this.P).get(entry2.getKey());
                Object value2 = entry2.getValue();
                boolean z = true;
                if (obj3 != value2) {
                    if (obj3 == null) {
                        z = false;
                    } else if (!obj3.equals(value2)) {
                        return false;
                    }
                }
                return z;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.O) {
            case 0:
                return new C0034Ai((C0242Ci) this.P);
            case 1:
                return new C4752hd2((C3681dd2) this.P, 0);
            default:
                return new C4752hd2((C3008b63) this.P, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.O) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((C3681dd2) this.P).remove(entry.getKey());
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((C3008b63) this.P).remove(entry2.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.O) {
            case 0:
                return ((C0242Ci) this.P).Q;
            case 1:
                return ((C3681dd2) this.P).size();
            default:
                return ((C3008b63) this.P).size();
        }
    }
}
