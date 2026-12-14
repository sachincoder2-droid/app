package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: e63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3810e63 implements Map.Entry, Comparable {
    public final Comparable O;
    public Object P;
    public final /* synthetic */ C3008b63 Q;

    public C3810e63(C3008b63 c3008b63, Comparable comparable, Object obj) {
        this.Q = c3008b63;
        this.O = comparable;
        this.P = obj;
    }

    public final Comparable a() {
        return this.O;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.O.compareTo(((C3810e63) obj).O);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.O;
        if (comparable == null) {
            zEquals = key == null;
        } else {
            zEquals = comparable.equals(key);
        }
        if (zEquals) {
            Object obj2 = this.P;
            Object value = entry.getValue();
            if (obj2 == null) {
                zEquals2 = value == null;
            } else {
                zEquals2 = obj2.equals(value);
            }
            if (zEquals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.P;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.O;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.P;
        return (obj != null ? obj.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.Q.i();
        Object obj2 = this.P;
        this.P = obj;
        return obj2;
    }

    public final String toString() {
        return NK.g(String.valueOf(this.O), "=", String.valueOf(this.P));
    }
}
