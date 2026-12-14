package defpackage;

/* JADX INFO: renamed from: rH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7336rH0 {
    public final double a;
    public final double b;
    public final double c;

    public C7336rH0(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7336rH0)) {
            return false;
        }
        C7336rH0 c7336rH0 = (C7336rH0) obj;
        return Double.compare(this.a, c7336rH0.a) == 0 && Double.compare(this.b, c7336rH0.b) == 0 && Double.compare(this.c, c7336rH0.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + AbstractC7055qD2.h(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Rules(cplRisePct=" + this.a + ", lowConversionPct=" + this.b + ", leadsDropPct=" + this.c + ")";
    }
}
