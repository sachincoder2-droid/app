package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class EU0 implements Map.Entry, WE0 {
    public final FU0 O;
    public final int P;

    public EU0(FU0 fu0, int i) {
        this.O = fu0;
        this.P = i;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (AbstractC2894ag3.b(entry.getKey(), getKey()) && AbstractC2894ag3.b(entry.getValue(), getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.O.O[this.P];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.O.P[this.P];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        FU0 fu0 = this.O;
        fu0.c();
        Object[] objArr = fu0.P;
        if (objArr == null) {
            int length = fu0.O.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            fu0.P = objArr;
        }
        int i = this.P;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
