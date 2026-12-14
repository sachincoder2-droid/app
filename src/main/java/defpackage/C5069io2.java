package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: renamed from: io2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5069io2 implements Collection, TE0 {
    public final Set O = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.O.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.O.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.O.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.O.containsAll(collection);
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
        return this.O.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.O.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.O.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.O.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }
}
