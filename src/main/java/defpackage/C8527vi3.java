package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: vi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8527vi3 extends AbstractC7445rg3 {
    public final transient C6741p33 Q;
    public final transient Object[] R;
    public final transient int S = 1;

    public C8527vi3(C6741p33 c6741p33, Object[] objArr) {
        this.Q = c6741p33;
        this.R = objArr;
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

    @Override // defpackage.Lb3
    public final int d(Object[] objArr) {
        Oe3 uh3 = this.P;
        if (uh3 == null) {
            uh3 = new Uh3(this);
            this.P = uh3;
        }
        return uh3.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Oe3 uh3 = this.P;
        if (uh3 == null) {
            uh3 = new Uh3(this);
            this.P = uh3;
        }
        return uh3.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.S;
    }
}
