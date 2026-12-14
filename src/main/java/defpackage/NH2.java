package defpackage;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class NH2 extends AbstractList implements HK0, RandomAccess {
    public final HK0 O;

    public NH2(HK0 hk0) {
        this.O = hk0;
    }

    @Override // defpackage.HK0
    public final void c(C1745Qu c1745Qu) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return (String) this.O.get(i);
    }

    @Override // defpackage.HK0
    public final Object getRaw(int i) {
        return this.O.getRaw(i);
    }

    @Override // defpackage.HK0
    public final List getUnderlyingElements() {
        return this.O.getUnderlyingElements();
    }

    @Override // defpackage.HK0
    public final HK0 getUnmodifiableView() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new MH2(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new LH2(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.O.size();
    }
}
