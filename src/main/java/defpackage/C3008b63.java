package defpackage;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: b63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3008b63 extends AbstractMap {
    public static final /* synthetic */ int U = 0;
    public Object[] O;
    public int P;
    public boolean R;
    public volatile C9059xi S;
    public Map Q = Collections.emptyMap();
    public Map T = Collections.emptyMap();

    public final int a() {
        return this.P;
    }

    public final Set b() {
        return this.Q.isEmpty() ? Collections.emptySet() : this.Q.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        i();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((C3810e63) this.O[iE]).setValue(obj);
        }
        i();
        if (this.O == null) {
            this.O = new Object[16];
        }
        int i = -(iE + 1);
        if (i >= 16) {
            return h().put(comparable, obj);
        }
        if (this.P == 16) {
            C3810e63 c3810e63 = (C3810e63) this.O[15];
            this.P = 15;
            h().put(c3810e63.O, c3810e63.P);
        }
        Object[] objArr = this.O;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.O[i] = new C3810e63(this, comparable, obj);
        this.P++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        i();
        if (this.P != 0) {
            this.O = null;
            this.P = 0;
        }
        if (this.Q.isEmpty()) {
            return;
        }
        this.Q.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.Q.containsKey(comparable);
    }

    public final C3810e63 d(int i) {
        if (i < this.P) {
            return (C3810e63) this.O[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public final int e(Comparable comparable) {
        int i = this.P;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((C3810e63) this.O[i2]).O);
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((C3810e63) this.O[i4]).O);
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.S == null) {
            this.S = new C9059xi(this, 2);
        }
        return this.S;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3008b63)) {
            return super.equals(obj);
        }
        C3008b63 c3008b63 = (C3008b63) obj;
        int size = size();
        if (size != c3008b63.size()) {
            return false;
        }
        int i = this.P;
        if (i != c3008b63.P) {
            return entrySet().equals(c3008b63.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!d(i2).equals(c3008b63.d(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.Q.equals(c3008b63.Q);
        }
        return true;
    }

    public final Object f(int i) {
        i();
        Object[] objArr = this.O;
        Object obj = ((C3810e63) objArr[i]).P;
        System.arraycopy(objArr, i + 1, objArr, i, (this.P - i) - 1);
        this.P--;
        if (!this.Q.isEmpty()) {
            Iterator it = h().entrySet().iterator();
            Object[] objArr2 = this.O;
            int i2 = this.P;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new C3810e63(this, (Comparable) entry.getKey(), entry.getValue());
            this.P++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((C3810e63) this.O[iE]).P : this.Q.get(comparable);
    }

    public final SortedMap h() {
        i();
        if (this.Q.isEmpty() && !(this.Q instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.Q = treeMap;
            this.T = treeMap.descendingMap();
        }
        return (SortedMap) this.Q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.P;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.O[i2].hashCode();
        }
        return this.Q.size() > 0 ? this.Q.hashCode() + iHashCode : iHashCode;
    }

    public final void i() {
        if (this.R) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        i();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return f(iE);
        }
        if (this.Q.isEmpty()) {
            return null;
        }
        return this.Q.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.Q.size() + this.P;
    }
}
