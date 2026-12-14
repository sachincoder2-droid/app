package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Ai, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0034Ai implements Iterator, Map.Entry {
    public int O;
    public int P = -1;
    public boolean Q;
    public final /* synthetic */ C0242Ci R;

    public C0034Ai(C0242Ci c0242Ci) {
        this.R = c0242Ci;
        this.O = c0242Ci.Q - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.Q) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i = this.P;
        C0242Ci c0242Ci = this.R;
        return AbstractC2894ag3.b(key, c0242Ci.e(i)) && AbstractC2894ag3.b(entry.getValue(), c0242Ci.i(this.P));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.Q) {
            return this.R.e(this.P);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.Q) {
            return this.R.i(this.P);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P < this.O;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.Q) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i = this.P;
        C0242Ci c0242Ci = this.R;
        Object objE = c0242Ci.e(i);
        Object objI = c0242Ci.i(this.P);
        return (objE == null ? 0 : objE.hashCode()) ^ (objI != null ? objI.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.P++;
        this.Q = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.Q) {
            throw new IllegalStateException();
        }
        this.R.f(this.P);
        this.P--;
        this.O--;
        this.Q = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.Q) {
            return this.R.h(this.P, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
