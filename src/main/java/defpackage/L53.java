package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class L53 implements Iterator {
    public final ArrayDeque O;
    public V23 P;

    public L53(X23 x23) {
        if (!(x23 instanceof Q53)) {
            this.O = null;
            this.P = (V23) x23;
            return;
        }
        Q53 q53 = (Q53) x23;
        ArrayDeque arrayDeque = new ArrayDeque(q53.U);
        this.O = arrayDeque;
        arrayDeque.push(q53);
        X23 x24 = q53.R;
        while (x24 instanceof Q53) {
            Q53 q54 = (Q53) x24;
            this.O.push(q54);
            x24 = q54.R;
        }
        this.P = (V23) x24;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final V23 next() {
        V23 v23;
        V23 v24 = this.P;
        if (v24 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.O;
            v23 = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            X23 x23 = ((Q53) arrayDeque.pop()).S;
            while (x23 instanceof Q53) {
                Q53 q53 = (Q53) x23;
                arrayDeque.push(q53);
                x23 = q53.R;
            }
            v23 = (V23) x23;
        } while (v23.g() == 0);
        this.P = v23;
        return v24;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
