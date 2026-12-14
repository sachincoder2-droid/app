package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class WN0 extends AbstractSet {
    public final /* synthetic */ int O;
    public final /* synthetic */ YN0 P;

    public /* synthetic */ WN0(YN0 yn0, int i) {
        this.O = i;
        this.P = yn0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.O) {
            case 0:
                this.P.clear();
                break;
            default:
                this.P.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        XN0 xn0A;
        Object obj2;
        Object value;
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                YN0 yn0 = this.P;
                yn0.getClass();
                Object key = entry.getKey();
                XN0 xn0 = null;
                if (key != null) {
                    try {
                        xn0A = yn0.a(key, false);
                    } catch (ClassCastException unused) {
                        xn0A = null;
                    }
                    break;
                } else {
                    xn0A = null;
                }
                if (xn0A != null && ((obj2 = xn0A.U) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    xn0 = xn0A;
                }
                return xn0 != null;
            default:
                return this.P.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.O) {
            case 0:
                return new VN0(this.P, 0);
            default:
                return new VN0(this.P, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        XN0 xn0A;
        Object obj2;
        Object value;
        switch (this.O) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                YN0 yn0 = this.P;
                yn0.getClass();
                Object key = entry.getKey();
                XN0 xn0 = null;
                if (key != null) {
                    try {
                        xn0A = yn0.a(key, false);
                    } catch (ClassCastException unused) {
                        xn0A = null;
                    }
                    break;
                } else {
                    xn0A = null;
                }
                if (xn0A != null && ((obj2 = xn0A.U) == (value = entry.getValue()) || (obj2 != null && obj2.equals(value)))) {
                    xn0 = xn0A;
                }
                if (xn0 == null) {
                    return false;
                }
                yn0.c(xn0, true);
                return true;
            default:
                YN0 yn1 = this.P;
                yn1.getClass();
                XN0 xn0A2 = null;
                if (obj != null) {
                    try {
                        xn0A2 = yn1.a(obj, false);
                        break;
                    } catch (ClassCastException unused2) {
                    }
                }
                if (xn0A2 != null) {
                    yn1.c(xn0A2, true);
                }
                return xn0A2 != null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.O) {
            case 0:
                break;
        }
        return this.P.Q;
    }
}
