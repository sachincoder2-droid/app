package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: renamed from: zQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9516zQ0 implements Collection, TE0 {
    public static final C9516zQ0 Q = new C9516zQ0(Q50.O);
    public final List O;
    public final int P;

    public C9516zQ0(List list) {
        this.O = list;
        this.P = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof C9248yQ0)) {
            return false;
        }
        return this.O.contains((C9248yQ0) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.O.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9516zQ0) {
            return AbstractC2894ag3.b(this.O, ((C9516zQ0) obj).O);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.O.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.O.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.O.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.P;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.O + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }
}
