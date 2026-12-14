package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5650l0 extends AbstractC3776e0 implements InterfaceC1246Lz0, Collection, TE0 {
    @Override // defpackage.J, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.J, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract AbstractC5650l0 e(int i, Object obj);

    public abstract AbstractC5650l0 f(Object obj);

    public AbstractC5650l0 h(Collection collection) {
        PB1 pb1I = i();
        pb1I.addAll(collection);
        return pb1I.f();
    }

    public abstract PB1 i();

    @Override // defpackage.AbstractC3776e0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract AbstractC5650l0 j(C5382k0 c5382k0);

    public abstract AbstractC5650l0 k(int i);

    public abstract AbstractC5650l0 l(int i, Object obj);

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.AbstractC3776e0, java.util.List
    public final List subList(int i, int i2) {
        return new C1143Kz0(this, i, i2);
    }
}
