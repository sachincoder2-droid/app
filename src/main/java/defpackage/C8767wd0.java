package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: wd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8767wd0 implements Iterator, TE0 {
    public final Iterator P;
    public Object R;
    public final /* synthetic */ X42 S;
    public final /* synthetic */ int O = 1;
    public int Q = -1;

    public C8767wd0(C9035xd0 c9035xd0) {
        this.S = c9035xd0;
        this.P = c9035xd0.a.iterator();
    }

    public void a() {
        Object next;
        C9035xd0 c9035xd0;
        do {
            Iterator it = this.P;
            if (!it.hasNext()) {
                this.Q = 0;
                return;
            } else {
                next = it.next();
                c9035xd0 = (C9035xd0) this.S;
            }
        } while (((Boolean) c9035xd0.c.k(next)).booleanValue() != c9035xd0.b);
        this.R = next;
        this.Q = 1;
    }

    public void b() {
        Iterator it = this.P;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((InterfaceC0139Bi0) ((C1187Lk0) this.S).c).k(next)).booleanValue()) {
                this.Q = 1;
                this.R = next;
                return;
            }
        }
        this.Q = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                if (this.Q == -1) {
                    a();
                }
                return this.Q == 1;
            default:
                if (this.Q == -1) {
                    b();
                }
                return this.Q == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                if (this.Q == -1) {
                    a();
                }
                if (this.Q == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.R;
                this.R = null;
                this.Q = -1;
                return obj;
            default:
                if (this.Q == -1) {
                    b();
                }
                if (this.Q == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.R;
                this.R = null;
                this.Q = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C8767wd0(C1187Lk0 c1187Lk0) {
        this.S = c1187Lk0;
        this.P = ((X42) c1187Lk0.b).iterator();
    }
}
