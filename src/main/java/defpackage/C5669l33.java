package defpackage;

import java.util.Iterator;

/* JADX INFO: renamed from: l33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5669l33 extends F23 {
    public final transient C6741p33 Q;
    public final transient AbstractC9415z23 R;

    public C5669l33(C6741p33 c6741p33, C6205n33 c6205n33) {
        this.Q = c6741p33;
        this.R = c6205n33;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.Q.get(obj) != null;
    }

    @Override // defpackage.AbstractC6200n23
    public final int d(Object[] objArr, int i) {
        return this.R.d(objArr, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.R.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
