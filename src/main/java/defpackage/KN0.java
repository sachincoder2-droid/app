package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class KN0 implements Iterator, TE0 {
    public String O;
    public boolean P;
    public final /* synthetic */ C0554Fi Q;

    public KN0(C0554Fi c0554Fi) {
        this.Q = c0554Fi;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws IOException {
        if (this.O == null && !this.P) {
            String line = ((BufferedReader) this.Q.b).readLine();
            this.O = line;
            if (line == null) {
                this.P = true;
            }
        }
        return this.O != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        String str = this.O;
        this.O = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
