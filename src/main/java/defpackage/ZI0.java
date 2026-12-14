package defpackage;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public final class ZI0 extends Number {
    public final String O;

    public ZI0(String str) {
        this.O = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.O);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZI0)) {
            return false;
        }
        Object obj2 = ((ZI0) obj).O;
        String str = this.O;
        return str == obj2 || str.equals(obj2);
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.O);
    }

    public final int hashCode() {
        return this.O.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.O;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return new BigDecimal(str).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(str);
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.O;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return new BigDecimal(str).longValue();
        }
    }

    public final String toString() {
        return this.O;
    }
}
