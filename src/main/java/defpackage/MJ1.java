package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MJ1 {
    public final String a;
    public final double b;
    public final double c;
    public final Double d;

    public MJ1(String str, double d, double d2, Double d3) {
        this.a = str;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MJ1)) {
            return false;
        }
        MJ1 mj1 = (MJ1) obj;
        return AbstractC2894ag3.b(this.a, mj1.a) && Double.compare(this.b, mj1.b) == 0 && Double.compare(this.c, mj1.c) == 0 && AbstractC2894ag3.b(this.d, mj1.d);
    }

    public final int hashCode() {
        int iH = AbstractC7055qD2.h(this.c, AbstractC7055qD2.h(this.b, this.a.hashCode() * 31, 31), 31);
        Double d = this.d;
        return iH + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        return "Position(symbol=" + this.a + ", qty=" + this.b + ", avgPrice=" + this.c + ", price=" + this.d + ")";
    }
}
