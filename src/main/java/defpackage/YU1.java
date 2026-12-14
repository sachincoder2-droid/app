package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class YU1 extends AbstractC4848i0 {
    public final List O;

    public YU1(List list) {
        this.O = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.O.add(AbstractC6552oM.z(i, this), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.O.clear();
    }

    @Override // defpackage.AbstractC4848i0
    public final int d() {
        return this.O.size();
    }

    @Override // defpackage.AbstractC4848i0
    public final Object e(int i) {
        return this.O.remove(AbstractC6552oM.y(i, this));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return this.O.get(AbstractC6552oM.y(i, this));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new XU1(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return new XU1(this, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        return this.O.set(AbstractC6552oM.y(i, this), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new XU1(this, i);
    }
}
