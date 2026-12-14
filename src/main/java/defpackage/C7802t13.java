package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: t13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C7802t13 extends AbstractCollection implements List {
    public final Object O;
    public Collection P;
    public final C7802t13 Q;
    public final Collection R;
    public final /* synthetic */ F13 S;
    public final /* synthetic */ F13 T;

    public C7802t13(F13 f13, Object obj, List list, C7802t13 c7802t13) {
        this.T = f13;
        this.S = f13;
        this.O = obj;
        this.P = list;
        this.Q = c7802t13;
        this.R = c7802t13 == null ? null : c7802t13.P;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        e();
        boolean zIsEmpty = this.P.isEmpty();
        ((List) this.P).add(i, obj);
        this.T.R++;
        if (zIsEmpty) {
            d();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.P).addAll(i, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        this.T.R += this.P.size() - size;
        if (size != 0) {
            return zAddAll;
        }
        d();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.P.clear();
        this.S.R -= size;
        f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        e();
        return this.P.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        e();
        return this.P.containsAll(collection);
    }

    public final void d() {
        C7802t13 c7802t13 = this.Q;
        if (c7802t13 != null) {
            c7802t13.d();
            return;
        }
        this.S.Q.put(this.O, this.P);
    }

    public final void e() {
        Collection collection;
        C7802t13 c7802t13 = this.Q;
        if (c7802t13 != null) {
            c7802t13.e();
            if (c7802t13.P != this.R) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.P.isEmpty() || (collection = (Collection) this.S.Q.get(this.O)) == null) {
                return;
            }
            this.P = collection;
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        e();
        return this.P.equals(obj);
    }

    public final void f() {
        C7802t13 c7802t13 = this.Q;
        if (c7802t13 != null) {
            c7802t13.f();
        } else if (this.P.isEmpty()) {
            this.S.Q.remove(this.O);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        e();
        return ((List) this.P).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        e();
        return this.P.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        e();
        return ((List) this.P).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        e();
        return new C3250c13(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        e();
        return ((List) this.P).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        e();
        return new C6999q13(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        e();
        Object objRemove = ((List) this.P).remove(i);
        this.T.R--;
        f();
        return objRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.P.removeAll(collection);
        if (zRemoveAll) {
            this.S.R += this.P.size() - size;
            f();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.P.retainAll(collection);
        if (zRetainAll) {
            this.S.R += this.P.size() - size;
            f();
        }
        return zRetainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        e();
        return ((List) this.P).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        e();
        return this.P.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        e();
        List listSubList = ((List) this.P).subList(i, i2);
        C7802t13 c7802t13 = this.Q;
        if (c7802t13 == null) {
            c7802t13 = this;
        }
        F13 f13 = this.T;
        f13.getClass();
        boolean z = listSubList instanceof RandomAccess;
        Object obj = this.O;
        return z ? new C5123j13(f13, obj, listSubList, c7802t13) : new C7802t13(f13, obj, listSubList, c7802t13);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        e();
        return this.P.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        e();
        return new C6999q13(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        e();
        boolean zRemove = this.P.remove(obj);
        if (zRemove) {
            this.S.R--;
            f();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e();
        boolean zIsEmpty = this.P.isEmpty();
        boolean zAdd = this.P.add(obj);
        if (zAdd) {
            this.S.R++;
            if (zIsEmpty) {
                d();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.P.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        this.S.R += this.P.size() - size;
        if (size != 0) {
            return zAddAll;
        }
        d();
        return true;
    }
}
