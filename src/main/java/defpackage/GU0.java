package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class GU0 extends AbstractC5114j0 {
    public final /* synthetic */ int O;
    public final FU0 P;

    public /* synthetic */ GU0(FU0 fu0, int i) {
        this.O = i;
        this.P = fu0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.O) {
            case 0:
                this.P.clear();
                break;
            default:
                this.P.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                FU0 fu0 = this.P;
                fu0.getClass();
                int iF = fu0.f(entry.getKey());
                if (iF < 0) {
                    return false;
                }
                return AbstractC2894ag3.b(fu0.P[iF], entry.getValue());
            default:
                return this.P.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.O) {
            case 0:
                return this.P.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // defpackage.AbstractC5114j0
    public final int d() {
        switch (this.O) {
            case 0:
                break;
        }
        return this.P.W;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.O) {
            case 0:
                break;
        }
        return this.P.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                FU0 fu0 = this.P;
                fu0.getClass();
                return new DU0(fu0, 0);
            default:
                FU0 fu1 = this.P;
                fu1.getClass();
                return new DU0(fu1, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                FU0 fu0 = this.P;
                fu0.c();
                int iF = fu0.f(entry.getKey());
                if (iF < 0 || !AbstractC2894ag3.b(fu0.P[iF], entry.getValue())) {
                    return false;
                }
                fu0.j(iF);
                return true;
            default:
                FU0 fu1 = this.P;
                fu1.c();
                int iF2 = fu1.f(obj);
                if (iF2 < 0) {
                    iF2 = -1;
                } else {
                    fu1.j(iF2);
                }
                return iF2 >= 0;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.O) {
            case 0:
                this.P.c();
                break;
            default:
                this.P.c();
                break;
        }
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.O) {
            case 0:
                this.P.c();
                break;
            default:
                this.P.c();
                break;
        }
        return super.retainAll(collection);
    }
}
