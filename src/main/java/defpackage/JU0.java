package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JU0 implements Map.Entry, TE0 {
    public final Object O;
    public final Object P;

    public JU0(Object obj, Object obj2) {
        this.O = obj;
        this.P = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
        return entry != null && AbstractC2894ag3.b(entry.getKey(), this.O) && AbstractC2894ag3.b(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.P;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.O;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Object value = getValue();
        return (value != null ? value.hashCode() : 0) ^ iHashCode;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.O);
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
