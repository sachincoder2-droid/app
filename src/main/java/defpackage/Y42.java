package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class Y42 implements Iterator, InterfaceC4174fU, TE0 {
    public int O;
    public Object P;
    public Iterator Q;
    public InterfaceC4174fU R;

    public final RuntimeException a() {
        int i = this.O;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.O);
    }

    public final void b(InterfaceC4174fU interfaceC4174fU, Object obj) {
        this.P = obj;
        this.O = 3;
        this.R = interfaceC4174fU;
    }

    @Override // defpackage.InterfaceC4174fU
    public final PU h() {
        return O50.O;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.O;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw a();
                }
                if (this.Q.hasNext()) {
                    this.O = 2;
                    return true;
                }
                this.Q = null;
            }
            this.O = 5;
            InterfaceC4174fU interfaceC4174fU = this.R;
            this.R = null;
            interfaceC4174fU.l(UG2.a);
        }
    }

    @Override // defpackage.InterfaceC4174fU
    public final void l(Object obj) {
        Gg3.i(obj);
        this.O = 4;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.O;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.O = 1;
            return this.Q.next();
        }
        if (i != 3) {
            throw a();
        }
        this.O = 0;
        Object obj = this.P;
        this.P = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
