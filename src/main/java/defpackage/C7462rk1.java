package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: rk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7462rk1 implements List, VE0 {
    public final C8266uk1 O;

    public C7462rk1(C8266uk1 c8266uk1) {
        this.O = c8266uk1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.O.c(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        C8266uk1 c8266uk1 = this.O;
        return c8266uk1.f(c8266uk1.Q, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.O.h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.O.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C8266uk1 c8266uk1 = this.O;
        c8266uk1.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c8266uk1.i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC7827t63.a(i, this);
        return this.O.O[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.O.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.O.l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C7998tk1(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C8266uk1 c8266uk1 = this.O;
        int i = c8266uk1.Q;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c8266uk1.O;
            while (!AbstractC2894ag3.b(obj, objArr[i2])) {
                i2--;
                if (i2 < 0) {
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C7998tk1(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.O.n(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C8266uk1 c8266uk1 = this.O;
        c8266uk1.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i = c8266uk1.Q;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c8266uk1.n(it.next());
        }
        return i != c8266uk1.Q;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C8266uk1 c8266uk1 = this.O;
        int i = c8266uk1.Q;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(c8266uk1.O[i2])) {
                c8266uk1.o(i2);
            }
        }
        return i != c8266uk1.Q;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        AbstractC7827t63.a(i, this);
        Object[] objArr = this.O.O;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.O.Q;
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
        this.O.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C7998tk1(i, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        AbstractC7827t63.a(i, this);
        return this.O.o(i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.O.f(i, collection);
    }
}
