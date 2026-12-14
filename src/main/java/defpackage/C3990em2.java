package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: em2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3990em2 implements Iterator, TE0 {
    public final C3166bh2 O;
    public final Iterator P;
    public int Q;
    public Map.Entry R;
    public Map.Entry S;
    public final /* synthetic */ int T;

    public C3990em2(C3166bh2 c3166bh2, Iterator it, int i) {
        this.T = i;
        this.O = c3166bh2;
        this.P = it;
        this.Q = c3166bh2.a().d;
        a();
    }

    public final void a() {
        this.R = this.S;
        Iterator it = this.P;
        this.S = it.hasNext() ? (Map.Entry) it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.S != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.T) {
            case 0:
                a();
                if (this.R != null) {
                    return new C3723dm2(this);
                }
                throw new IllegalStateException();
            case 1:
                Map.Entry entry = this.S;
                if (entry == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry.getKey();
            default:
                Map.Entry entry2 = this.S;
                if (entry2 == null) {
                    throw new IllegalStateException();
                }
                a();
                return entry2.getValue();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        C3166bh2 c3166bh2 = this.O;
        if (c3166bh2.a().d != this.Q) {
            throw new ConcurrentModificationException();
        }
        Map.Entry entry = this.R;
        if (entry == null) {
            throw new IllegalStateException();
        }
        c3166bh2.remove(entry.getKey());
        this.R = null;
        this.Q = c3166bh2.a().d;
    }
}
