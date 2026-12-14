package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MH2 implements Iterator {
    public final /* synthetic */ int O;
    public final Iterator P;

    public MH2(Iterator it, int i) {
        this.O = i;
        switch (i) {
            case 2:
                this.P = it;
                break;
            default:
                it.getClass();
                this.P = it;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.P.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                return (String) this.P.next();
            case 1:
                return ((Map.Entry) this.P.next()).getValue();
            default:
                Map.Entry entry = (Map.Entry) this.P.next();
                entry.getValue();
                return entry;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.O) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                this.P.remove();
                return;
            default:
                this.P.remove();
                return;
        }
    }

    public MH2(NH2 nh2) {
        this.O = 0;
        this.P = nh2.O.iterator();
    }
}
