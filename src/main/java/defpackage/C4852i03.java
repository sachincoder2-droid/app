package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: i03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4852i03 extends RZ2 {
    public final transient C6458o03 Q;
    public final transient IZ2 R;

    public C4852i03(C6458o03 c6458o03, C5654l03 c5654l03) {
        this.Q = c6458o03;
        this.R = c5654l03;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.Q.get(obj) != null;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final int d(Object[] objArr) {
        return this.R.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.R.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.Q.T;
    }
}
