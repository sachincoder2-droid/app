package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class PD implements Iterator, TE0 {
    public final int O;
    public final int P;
    public boolean Q;
    public int R;

    public PD(char c, char c2, int i) {
        this.O = i;
        this.P = c2;
        boolean z = false;
        if (i <= 0 ? AbstractC2894ag3.c(c, c2) >= 0 : AbstractC2894ag3.c(c, c2) <= 0) {
            z = true;
        }
        this.Q = z;
        this.R = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Q;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.R;
        if (i != this.P) {
            this.R = this.O + i;
        } else {
            if (!this.Q) {
                throw new NoSuchElementException();
            }
            this.Q = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
