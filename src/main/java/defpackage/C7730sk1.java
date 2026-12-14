package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: sk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7730sk1 implements List, VE0 {
    public final List O;
    public final int P;
    public int Q;

    public C7730sk1(List list, int i, int i2) {
        this.O = list;
        this.P = i;
        this.Q = i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i = this.Q;
        this.Q = i + 1;
        this.O.add(i, obj);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        this.O.addAll(i + this.P, collection);
        this.Q = collection.size() + this.Q;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i = this.Q - 1;
        int i2 = this.P;
        if (i2 <= i) {
            while (true) {
                this.O.remove(i);
                if (i == i2) {
                    break;
                } else {
                    i--;
                }
            }
        }
        this.Q = i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.Q;
        for (int i2 = this.P; i2 < i; i2++) {
            if (AbstractC2894ag3.b(this.O.get(i2), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC7827t63.a(i, this);
        return this.O.get(i + this.P);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i = this.Q;
        int i2 = this.P;
        for (int i3 = i2; i3 < i; i3++) {
            if (AbstractC2894ag3.b(this.O.get(i3), obj)) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.Q == this.P;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C7998tk1(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i = this.Q - 1;
        int i2 = this.P;
        if (i2 > i) {
            return -1;
        }
        while (!AbstractC2894ag3.b(this.O.get(i), obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C7998tk1(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i = this.Q;
        for (int i2 = this.P; i2 < i; i2++) {
            List list = this.O;
            if (AbstractC2894ag3.b(list.get(i2), obj)) {
                list.remove(i2);
                this.Q--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i = this.Q;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i != this.Q;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i = this.Q;
        int i2 = i - 1;
        int i3 = this.P;
        if (i3 <= i2) {
            while (true) {
                List list = this.O;
                if (!collection.contains(list.get(i2))) {
                    list.remove(i2);
                    this.Q--;
                }
                if (i2 == i3) {
                    break;
                }
                i2--;
            }
        }
        return i != this.Q;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        AbstractC7827t63.a(i, this);
        return this.O.set(i + this.P, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.Q - this.P;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        AbstractC7827t63.b(this, i, i2);
        return new C7730sk1(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.O.add(i + this.P, obj);
        this.Q++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C7998tk1(i, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.O.addAll(this.Q, collection);
        this.Q = collection.size() + this.Q;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        AbstractC7827t63.a(i, this);
        Object objRemove = this.O.remove(i + this.P);
        this.Q--;
        return objRemove;
    }
}
