package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZT0 {
    public final double a;
    public final Double b;
    public final Double c;

    public ZT0(double d, Double d2, Double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZT0)) {
            return false;
        }
        ZT0 zt0 = (ZT0) obj;
        return Double.compare(this.a, zt0.a) == 0 && AbstractC2894ag3.b(this.b, zt0.b) && AbstractC2894ag3.b(this.c, zt0.c);
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        return iHashCode2 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "Macd(line=" + this.a + ", signal=" + this.b + ", histogram=" + this.c + ")";
    }
}
