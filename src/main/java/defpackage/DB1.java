package defpackage;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DB1 extends AbstractMap implements KB1, Map, XE0 {
    public BB1 O;
    public UF0 P = new UF0(4);
    public C6795pF2 Q;
    public Object R;
    public int S;
    public int T;

    public DB1(BB1 bb1) {
        this.O = bb1;
        this.Q = bb1.O;
        bb1.getClass();
        this.T = bb1.P;
    }

    @Override // defpackage.KB1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BB1 build() {
        C6795pF2 c6795pF2 = this.Q;
        BB1 bb1 = this.O;
        if (c6795pF2 != bb1.O) {
            this.P = new UF0(4);
            bb1 = new BB1(this.Q, this.T);
        }
        this.O = bb1;
        return bb1;
    }

    public final void b(int i) {
        this.T = i;
        this.S++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.Q = C6795pF2.e;
        b(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.Q.d(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new FB1(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.Q.g(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new FB1(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.R = null;
        this.Q = this.Q.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.R;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        BB1 bb1Build = null;
        BB1 bb1 = map instanceof BB1 ? (BB1) map : null;
        if (bb1 == null) {
            DB1 db1 = map instanceof DB1 ? (DB1) map : null;
            if (db1 != null) {
                bb1Build = db1.build();
            }
        } else {
            bb1Build = bb1;
        }
        if (bb1Build == null) {
            super.putAll(map);
            return;
        }
        FY fy = new FY();
        fy.a = 0;
        int i = this.T;
        this.Q = this.Q.m(bb1Build.O, 0, fy, this);
        int i2 = (bb1Build.P + i) - fy.a;
        if (i != i2) {
            b(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.T;
        C6795pF2 c6795pF2O = this.Q.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c6795pF2O == null) {
            c6795pF2O = C6795pF2.e;
        }
        this.Q = c6795pF2O;
        return i != this.T;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.T;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new HU0(this, 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.R = null;
        C6795pF2 c6795pF2N = this.Q.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c6795pF2N == null) {
            c6795pF2N = C6795pF2.e;
        }
        this.Q = c6795pF2N;
        return this.R;
    }
}
