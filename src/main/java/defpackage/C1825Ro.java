package defpackage;

/* JADX INFO: renamed from: Ro, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1825Ro {
    public final double a;
    public final double b;
    public final double c;

    public C1825Ro(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1825Ro)) {
            return false;
        }
        C1825Ro c1825Ro = (C1825Ro) obj;
        return Double.compare(this.a, c1825Ro.a) == 0 && Double.compare(this.b, c1825Ro.b) == 0 && Double.compare(this.c, c1825Ro.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + AbstractC7055qD2.h(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Bands(lower=" + this.a + ", mid=" + this.b + ", upper=" + this.c + ")";
    }
}
