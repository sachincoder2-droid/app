package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: dd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3681dd2 extends AbstractMap {
    public static final /* synthetic */ int U = 0;
    public final int O;
    public boolean R;
    public volatile C9059xi S;
    public List P = Collections.emptyList();
    public Map Q = Collections.emptyMap();
    public Map T = Collections.emptyMap();

    public C3681dd2(int i) {
        this.O = i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0038 A[SYNTHETIC] */
    public final int a(Comparable comparable) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.P.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = comparable.compareTo(((C4484gd2) this.P.get(i3)).O);
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((C4484gd2) this.P.get(i4)).O);
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = comparable.compareTo(((C4484gd2) this.P.get(i3)).O);
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    public final void b() {
        if (this.R) {
            throw new UnsupportedOperationException();
        }
    }

    public final Map.Entry c(int i) {
        return (Map.Entry) this.P.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.P.isEmpty()) {
            this.P.clear();
        }
        if (this.Q.isEmpty()) {
            return;
        }
        this.Q.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.Q.containsKey(comparable);
    }

    public final Iterable d() {
        return this.Q.isEmpty() ? F63.b : this.Q.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.Q.isEmpty() && !(this.Q instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.Q = treeMap;
            this.T = treeMap.descendingMap();
        }
        return (SortedMap) this.Q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.S == null) {
            this.S = new C9059xi(this, 1);
        }
        return this.S;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3681dd2)) {
            return super.equals(obj);
        }
        C3681dd2 c3681dd2 = (C3681dd2) obj;
        int size = size();
        if (size != c3681dd2.size()) {
            return false;
        }
        int size2 = this.P.size();
        if (size2 != c3681dd2.P.size()) {
            return entrySet().equals(c3681dd2.entrySet());
        }
        for (int i = 0; i < size2; i++) {
            if (!c(i).equals(c3681dd2.c(i))) {
                return false;
            }
        }
        if (size2 != size) {
            return this.Q.equals(c3681dd2.Q);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int iA = a(comparable);
        if (iA >= 0) {
            return ((C4484gd2) this.P.get(iA)).setValue(obj);
        }
        b();
        boolean zIsEmpty = this.P.isEmpty();
        int i = this.O;
        if (zIsEmpty && !(this.P instanceof ArrayList)) {
            this.P = new ArrayList(i);
        }
        int i2 = -(iA + 1);
        if (i2 >= i) {
            return e().put(comparable, obj);
        }
        if (this.P.size() == i) {
            C4484gd2 c4484gd2 = (C4484gd2) this.P.remove(i - 1);
            e().put(c4484gd2.O, c4484gd2.P);
        }
        this.P.add(i2, new C4484gd2(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? ((C4484gd2) this.P.get(iA)).P : this.Q.get(comparable);
    }

    public final Object h(int i) {
        b();
        Object obj = ((C4484gd2) this.P.remove(i)).P;
        if (!this.Q.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.P;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new C4484gd2(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.P.size();
        int iHashCode = 0;
        for (int i = 0; i < size; i++) {
            iHashCode += ((C4484gd2) this.P.get(i)).hashCode();
        }
        return this.Q.size() > 0 ? iHashCode + this.Q.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return h(iA);
        }
        if (this.Q.isEmpty()) {
            return null;
        }
        return this.Q.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Q.size() + this.P.size();
    }
}
