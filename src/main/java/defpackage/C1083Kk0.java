package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Kk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1083Kk0 implements Iterator, TE0 {
    public final /* synthetic */ int O;
    public int P;
    public Object Q;
    public final Object R;

    public C1083Kk0(Object obj, Map map) {
        this.O = 2;
        this.Q = obj;
        this.R = map;
    }

    public void a() {
        int i = this.P;
        C1187Lk0 c1187Lk0 = (C1187Lk0) this.R;
        Object objA = i == -2 ? ((InterfaceC0035Ai0) c1187Lk0.b).a() : ((InterfaceC0139Bi0) c1187Lk0.c).k(this.Q);
        this.Q = objA;
        this.P = objA == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C3730do2 c3730do2;
        Iterator it;
        switch (this.O) {
            case 0:
                if (this.P < 0) {
                    a();
                }
                return this.P == 1;
            case 1:
                return ((Y42) this.Q).hasNext();
            case 2:
                return this.P < ((Map) this.R).size();
        }
        while (true) {
            int i = this.P;
            c3730do2 = (C3730do2) this.R;
            int i2 = c3730do2.b;
            it = (Iterator) this.Q;
            if (i < i2 && it.hasNext()) {
                it.next();
                this.P++;
            }
        }
        return this.P < c3730do2.c && it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        C3730do2 c3730do2;
        Iterator it;
        switch (this.O) {
            case 0:
                if (this.P < 0) {
                    a();
                }
                if (this.P == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.Q;
                this.P = -1;
                return obj;
            case 1:
                return ((Y42) this.Q).next();
            case 2:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.Q;
                this.P++;
                Object obj3 = ((Map) this.R).get(obj2);
                if (obj3 != null) {
                    this.Q = ((ZN0) obj3).b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
        }
        while (true) {
            int i = this.P;
            c3730do2 = (C3730do2) this.R;
            int i2 = c3730do2.b;
            it = (Iterator) this.Q;
            if (i < i2 && it.hasNext()) {
                it.next();
                this.P++;
            }
        }
        int i3 = this.P;
        if (i3 >= c3730do2.c) {
            throw new NoSuchElementException();
        }
        this.P = i3 + 1;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.P;
                if (i != -1) {
                    ((C5319jk1) this.R).k(i);
                    this.P = -1;
                    return;
                }
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1083Kk0(C3730do2 c3730do2) {
        this.O = 3;
        this.R = c3730do2;
        this.Q = c3730do2.a.iterator();
    }

    public C1083Kk0(C1187Lk0 c1187Lk0) {
        this.O = 0;
        this.R = c1187Lk0;
        this.P = -2;
    }

    public C1083Kk0(C5319jk1 c5319jk1) {
        this.O = 1;
        this.R = c5319jk1;
        this.P = -1;
        this.Q = AbstractC2734a52.c(new C4785hk1(c5319jk1, this, null));
    }
}
