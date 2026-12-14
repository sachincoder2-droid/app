package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class XN0 implements Map.Entry {
    public XN0 O;
    public XN0 P;
    public XN0 Q;
    public XN0 R;
    public XN0 S;
    public final Object T;
    public Object U;
    public int V;

    public XN0() {
        this.T = null;
        this.S = this;
        this.R = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object obj2 = this.T;
        if (obj2 == null) {
            if (entry.getKey() != null) {
                return false;
            }
        } else if (!obj2.equals(entry.getKey())) {
            return false;
        }
        Object obj3 = this.U;
        if (obj3 == null) {
            if (entry.getValue() != null) {
                return false;
            }
        } else if (!obj3.equals(entry.getValue())) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.T;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.U;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.T;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.U;
        return (obj2 != null ? obj2.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.U;
        this.U = obj;
        return obj2;
    }

    public final String toString() {
        return this.T + "=" + this.U;
    }

    public XN0(XN0 xn0, Object obj, XN0 xn1, XN0 xn2) {
        this.O = xn0;
        this.T = obj;
        this.V = 1;
        this.R = xn1;
        this.S = xn2;
        xn2.R = this;
        xn1.S = this;
    }
}
