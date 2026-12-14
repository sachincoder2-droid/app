package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class Hi3 extends AbstractC7445rg3 {
    public final transient C6741p33 Q;
    public final transient Oe3 R;

    public Hi3(C6741p33 c6741p33, Wi3 wi3) {
        this.Q = c6741p33;
        this.R = wi3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.Q.get(obj) != null;
    }

    @Override // defpackage.Lb3
    public final int d(Object[] objArr) {
        return this.R.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.R.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.Q.getClass();
        return 1;
    }
}
