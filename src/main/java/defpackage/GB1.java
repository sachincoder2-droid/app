package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class GB1 implements Iterator, TE0 {
    public final /* synthetic */ int O = 0;
    public final Iterator P;

    public GB1(DB1 db1) {
        AbstractC7063qF2[] abstractC7063qF2Arr = new AbstractC7063qF2[8];
        for (int i = 0; i < 8; i++) {
            abstractC7063qF2Arr[i] = new C7598sF2(this);
        }
        this.P = new EB1(db1, abstractC7063qF2Arr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                return ((EB1) this.P).Q;
            default:
                return this.P.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                return (Map.Entry) ((EB1) this.P).next();
            default:
                return (AbstractC3067bK2) this.P.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                ((EB1) this.P).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public GB1(YJ2 yj2) {
        this.P = yj2.X.iterator();
    }
}
