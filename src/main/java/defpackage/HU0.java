package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class HU0 extends AbstractCollection implements Collection, UE0 {
    public final /* synthetic */ int O;
    public final Object P;

    public /* synthetic */ HU0(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.O) {
            case 0:
                ((FU0) this.P).clear();
                break;
            default:
                ((DB1) this.P).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                return ((FU0) this.P).containsValue(obj);
            default:
                return ((DB1) this.P).containsValue(obj);
        }
    }

    public final int d() {
        switch (this.O) {
            case 0:
                return ((FU0) this.P).W;
            default:
                DB1 db1 = (DB1) this.P;
                db1.getClass();
                return db1.T;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.O) {
            case 0:
                return ((FU0) this.P).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                FU0 fu0 = (FU0) this.P;
                fu0.getClass();
                return new DU0(fu0, 2);
            default:
                AbstractC7063qF2[] abstractC7063qF2Arr = new AbstractC7063qF2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC7063qF2Arr[i] = new C7330rF2(2);
                }
                return new HB1((DB1) this.P, abstractC7063qF2Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        int i;
        switch (this.O) {
            case 0:
                FU0 fu0 = (FU0) this.P;
                fu0.c();
                int i2 = fu0.T;
                while (true) {
                    i = -1;
                    i2--;
                    if (i2 >= 0) {
                        if (fu0.Q[i2] >= 0 && AbstractC2894ag3.b(fu0.P[i2], obj)) {
                            i = i2;
                        }
                    }
                }
                if (i < 0) {
                    return false;
                }
                fu0.j(i);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.O) {
            case 0:
                ((FU0) this.P).c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.O) {
            case 0:
                ((FU0) this.P).c();
                break;
        }
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return d();
    }
}
