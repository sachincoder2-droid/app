package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: f03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4048f03 extends RZ2 {
    public final transient C6458o03 Q;
    public final transient Object[] R;
    public final transient int S;

    public C4048f03(C6458o03 c6458o03, Object[] objArr, int i) {
        this.Q = c6458o03;
        this.R = objArr;
        this.S = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.Q.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.AbstractC7946tZ2
    public final int d(Object[] objArr) {
        IZ2 c3245c03 = this.P;
        if (c3245c03 == null) {
            c3245c03 = new C3245c03(this);
            this.P = c3245c03;
        }
        return c3245c03.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        IZ2 c3245c03 = this.P;
        if (c3245c03 == null) {
            c3245c03 = new C3245c03(this);
            this.P = c3245c03;
        }
        return c3245c03.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.S;
    }
}
