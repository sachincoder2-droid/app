package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DX1 implements Iterable {
    public AX1 O;
    public AX1 P;
    public final WeakHashMap Q = new WeakHashMap();
    public int R = 0;

    public AX1 d(Object obj) {
        AX1 ax1 = this.O;
        while (ax1 != null && !ax1.O.equals(obj)) {
            ax1 = ax1.Q;
        }
        return ax1;
    }

    public Object e(Object obj) {
        AX1 ax1D = d(obj);
        if (ax1D == null) {
            return null;
        }
        this.R--;
        WeakHashMap weakHashMap = this.Q;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((CX1) it.next()).a(ax1D);
            }
        }
        AX1 ax1 = ax1D.R;
        if (ax1 != null) {
            ax1.Q = ax1D.Q;
        } else {
            this.O = ax1D.Q;
        }
        AX1 ax2 = ax1D.Q;
        if (ax2 != null) {
            ax2.R = ax1;
        } else {
            this.P = ax1;
        }
        ax1D.Q = null;
        ax1D.R = null;
        return ax1D.P;
    }

    public final boolean equals(Object obj) {
        C9545zX1 c9545zX1;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DX1)) {
            return false;
        }
        DX1 dx1 = (DX1) obj;
        if (this.R != dx1.R) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = dx1.iterator();
        while (true) {
            c9545zX1 = (C9545zX1) it;
            if (!c9545zX1.hasNext()) {
                break;
            }
            C9545zX1 c9545zX2 = (C9545zX1) it2;
            if (!c9545zX2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) c9545zX1.next();
            Object next = c9545zX2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (c9545zX1.hasNext() || ((C9545zX1) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            C9545zX1 c9545zX1 = (C9545zX1) it;
            if (!c9545zX1.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) c9545zX1.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C9545zX1 c9545zX1 = new C9545zX1(this.O, this.P, 0);
        this.Q.put(c9545zX1, Boolean.FALSE);
        return c9545zX1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C9545zX1 c9545zX1 = (C9545zX1) it;
            if (!c9545zX1.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) c9545zX1.next()).toString());
            if (c9545zX1.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
