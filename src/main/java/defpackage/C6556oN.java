package defpackage;

/* JADX INFO: renamed from: oN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6556oN {
    public double a;
    public double b;

    public C6556oN(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6556oN)) {
            return false;
        }
        C6556oN c6556oN = (C6556oN) obj;
        return Double.compare(this.a, c6556oN.a) == 0 && Double.compare(this.b, c6556oN.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.a + ", _imaginary=" + this.b + ')';
    }
}
