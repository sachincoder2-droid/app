package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AX1 implements Map.Entry {
    public final Object O;
    public final Object P;
    public AX1 Q;
    public AX1 R;

    public AX1(Object obj, Object obj2) {
        this.O = obj;
        this.P = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AX1)) {
            return false;
        }
        AX1 ax1 = (AX1) obj;
        return this.O.equals(ax1.O) && this.P.equals(ax1.P);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.O;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.P;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.O.hashCode() ^ this.P.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.O + "=" + this.P;
    }
}
