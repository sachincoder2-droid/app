package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class B30 implements Iterator, TE0 {
    public final /* synthetic */ int O = 0;
    public final Iterator P;
    public int Q;

    public B30(Iterator it) {
        this.P = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.O) {
            case 0:
                break;
            case 1:
                return this.P.hasNext();
            default:
                return this.Q > 0 && this.P.hasNext();
        }
        while (true) {
            int i = this.Q;
            it = this.P;
            if (i > 0 && it.hasNext()) {
                it.next();
                this.Q--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.O) {
            case 0:
                break;
            case 1:
                int i = this.Q;
                this.Q = i + 1;
                if (i >= 0) {
                    return new C2390Wz0(i, this.P.next());
                }
                AbstractC6820pM.q();
                throw null;
            default:
                int i2 = this.Q;
                if (i2 == 0) {
                    throw new NoSuchElementException();
                }
                this.Q = i2 - 1;
                return this.P.next();
        }
        while (true) {
            int i3 = this.Q;
            it = this.P;
            if (i3 > 0 && it.hasNext()) {
                it.next();
                this.Q--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public B30(C30 c30, byte b) {
        this.Q = c30.c;
        this.P = c30.b.iterator();
    }

    public B30(C30 c30) {
        this.P = c30.b.iterator();
        this.Q = c30.c;
    }
}
