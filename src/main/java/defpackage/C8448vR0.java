package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: vR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8448vR0 implements Iterator, TE0 {
    public final long O;
    public final long P;
    public boolean Q;
    public long R;

    public C8448vR0(long j, long j2, long j3) {
        this.O = j3;
        this.P = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.Q = z;
        this.R = z ? j : j2;
    }

    public final long a() {
        long j = this.R;
        if (j != this.P) {
            this.R = this.O + j;
        } else {
            if (!this.Q) {
                throw new NoSuchElementException();
            }
            this.Q = false;
        }
        return j;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.Q;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Long.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
