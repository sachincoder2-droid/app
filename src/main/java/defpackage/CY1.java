package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class CY1 implements Set, TE0 {
    public final /* synthetic */ C5319jk1 O;

    public CY1(C5319jk1 c5319jk1) {
        this.O = c5319jk1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.O.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.O.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.O.g();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.O.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return UN1.e(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return UN1.f(this, objArr);
    }
}
