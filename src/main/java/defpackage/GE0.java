package defpackage;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class GE0 extends BE0 {
    public final Serializable O;

    public GE0(Boolean bool) {
        bool.getClass();
        this.O = bool;
    }

    public static boolean m(GE0 ge0) {
        Serializable serializable = ge0.O;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // defpackage.BE0
    public final BE0 d() {
        return this;
    }

    @Override // defpackage.BE0
    public final boolean e() {
        Serializable serializable = this.O;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(l());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GE0.class != obj.getClass()) {
            return false;
        }
        GE0 ge0 = (GE0) obj;
        Serializable serializable = this.O;
        Serializable serializable2 = ge0.O;
        if (serializable == null) {
            return serializable2 == null;
        }
        if (m(this) && m(ge0)) {
            return k().longValue() == ge0.k().longValue();
        }
        if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
            return serializable.equals(serializable2);
        }
        double dDoubleValue = k().doubleValue();
        double dDoubleValue2 = ge0.k().doubleValue();
        if (dDoubleValue != dDoubleValue2) {
            return Double.isNaN(dDoubleValue) && Double.isNaN(dDoubleValue2);
        }
        return true;
    }

    @Override // defpackage.BE0
    public final double f() {
        return this.O instanceof Number ? k().doubleValue() : Double.parseDouble(l());
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.O;
        if (serializable == null) {
            return 31;
        }
        if (m(this)) {
            jDoubleToLongBits = k().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(k().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // defpackage.BE0
    public final long j() {
        return this.O instanceof Number ? k().longValue() : Long.parseLong(l());
    }

    @Override // defpackage.BE0
    public final Number k() {
        Serializable serializable = this.O;
        return serializable instanceof String ? new ZI0((String) serializable) : (Number) serializable;
    }

    @Override // defpackage.BE0
    public final String l() {
        Serializable serializable = this.O;
        if (serializable instanceof Number) {
            return k().toString();
        }
        return serializable instanceof Boolean ? ((Boolean) serializable).toString() : (String) serializable;
    }

    public GE0(Number number) {
        number.getClass();
        this.O = number;
    }

    public GE0(String str) {
        str.getClass();
        this.O = str;
    }
}
