package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2706a0 implements Iterator, TE0 {
    public int O = 2;
    public Object P;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.O;
        if (i == 4) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return true;
        }
        if (iC != 2) {
            this.O = 4;
            a();
            if (this.O == 1) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.O = 2;
        return this.P;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
