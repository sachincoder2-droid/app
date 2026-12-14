package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JY1 {
    public final long a;
    public final long b;
    public final double c;

    public JY1(double d, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JY1)) {
            return false;
        }
        JY1 jy1 = (JY1) obj;
        return this.a == jy1.a && this.b == jy1.b && Double.compare(this.c, jy1.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "LoopInfo(firstUs=" + this.a + ", loopUs=" + this.b + ", frameUs=" + this.c + ")";
    }
}
