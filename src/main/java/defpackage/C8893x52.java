package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: x52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8893x52 extends AbstractC5114j0 implements Serializable {
    public static final C8893x52 P;
    public final FU0 O;

    static {
        FU0 fu0 = FU0.b0;
        P = new C8893x52(FU0.b0);
    }

    public C8893x52(FU0 fu0) {
        this.O = fu0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.O.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        this.O.c();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.O.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.O.containsKey(obj);
    }

    @Override // defpackage.AbstractC5114j0
    public final int d() {
        return this.O.W;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.O.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        FU0 fu0 = this.O;
        fu0.getClass();
        return new DU0(fu0, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        FU0 fu0 = this.O;
        fu0.c();
        int iF = fu0.f(obj);
        if (iF < 0) {
            iF = -1;
        } else {
            fu0.j(iF);
        }
        return iF >= 0;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        this.O.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        this.O.c();
        return super.retainAll(collection);
    }

    public C8893x52() {
        this(new FU0());
    }
}
