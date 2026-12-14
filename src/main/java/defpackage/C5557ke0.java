package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: ke0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5557ke0 implements Iterator, TE0 {
    public final Iterator O;
    public Iterator P;
    public final /* synthetic */ C5825le0 Q;

    public C5557ke0(C5825le0 c5825le0) {
        this.Q = c5825le0;
        this.O = c5825le0.a.iterator();
    }

    public final boolean a() {
        Iterator it = this.P;
        if (it != null && !it.hasNext()) {
            this.P = null;
        }
        while (this.P == null) {
            Iterator it2 = this.O;
            if (!it2.hasNext()) {
                return false;
            }
            Object next = it2.next();
            C5825le0 c5825le0 = this.Q;
            Iterator it3 = (Iterator) c5825le0.c.k(c5825le0.b.k(next));
            if (it3.hasNext()) {
                this.P = it3;
                break;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (a()) {
            return this.P.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
