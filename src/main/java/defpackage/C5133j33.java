package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: j33, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5133j33 extends F23 {
    public final transient C6741p33 Q;
    public final transient Object[] R;
    public final transient int S = 1;

    public C5133j33(C6741p33 c6741p33, Object[] objArr) {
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

    @Override // defpackage.AbstractC6200n23
    public final int d(Object[] objArr, int i) {
        AbstractC9415z23 c4599h33 = this.P;
        if (c4599h33 == null) {
            c4599h33 = new C4599h33(this);
            this.P = c4599h33;
        }
        return c4599h33.d(objArr, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC9415z23 c4599h33 = this.P;
        if (c4599h33 == null) {
            c4599h33 = new C4599h33(this);
            this.P = c4599h33;
        }
        return c4599h33.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.S;
    }
}
