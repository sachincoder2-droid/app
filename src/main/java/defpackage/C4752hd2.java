package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: hd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4752hd2 implements Iterator {
    public final /* synthetic */ int O;
    public int P = -1;
    public boolean Q;
    public Iterator R;
    public final /* synthetic */ AbstractMap S;

    public /* synthetic */ C4752hd2(AbstractMap abstractMap, int i) {
        this.O = i;
        this.S = abstractMap;
    }

    public Iterator a() {
        if (this.R == null) {
            this.R = ((C3681dd2) this.S).Q.entrySet().iterator();
        }
        return this.R;
    }

    public Iterator b() {
        if (this.R == null) {
            this.R = ((C3008b63) this.S).Q.entrySet().iterator();
        }
        return this.R;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.O) {
            case 0:
                int i = this.P + 1;
                C3681dd2 c3681dd2 = (C3681dd2) this.S;
                if (i >= c3681dd2.P.size()) {
                    return !c3681dd2.Q.isEmpty() && a().hasNext();
                }
                return true;
            default:
                boolean z = true;
                int i2 = this.P + 1;
                C3008b63 c3008b63 = (C3008b63) this.S;
                if (i2 >= c3008b63.P) {
                    if (c3008b63.Q.isEmpty()) {
                        z = false;
                    } else if (!b().hasNext()) {
                        return false;
                    }
                }
                return z;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.O) {
            case 0:
                this.Q = true;
                int i = this.P + 1;
                this.P = i;
                C3681dd2 c3681dd2 = (C3681dd2) this.S;
                return i < c3681dd2.P.size() ? (Map.Entry) c3681dd2.P.get(this.P) : (Map.Entry) a().next();
            default:
                this.Q = true;
                int i2 = this.P + 1;
                this.P = i2;
                C3008b63 c3008b63 = (C3008b63) this.S;
                return i2 < c3008b63.P ? (C3810e63) c3008b63.O[i2] : (Map.Entry) b().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractMap abstractMap = this.S;
        switch (this.O) {
            case 0:
                if (!this.Q) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.Q = false;
                int i = C3681dd2.U;
                C3681dd2 c3681dd2 = (C3681dd2) abstractMap;
                c3681dd2.b();
                if (this.P >= c3681dd2.P.size()) {
                    a().remove();
                    return;
                }
                int i2 = this.P;
                this.P = i2 - 1;
                c3681dd2.h(i2);
                return;
            default:
                if (!this.Q) {
                    throw new IllegalStateException("remove() was called before next()");
                }
                this.Q = false;
                int i3 = C3008b63.U;
                C3008b63 c3008b63 = (C3008b63) abstractMap;
                c3008b63.i();
                int i4 = this.P;
                if (i4 >= c3008b63.P) {
                    b().remove();
                    return;
                } else {
                    this.P = i4 - 1;
                    c3008b63.f(i4);
                    return;
                }
        }
    }
}
