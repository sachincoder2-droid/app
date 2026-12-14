package defpackage;

/* JADX INFO: renamed from: nl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6396nl2 {
    public final double a;
    public final long b;

    public C6396nl2(double d, long j) {
        this.a = d;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6396nl2)) {
            return false;
        }
        C6396nl2 c6396nl2 = (C6396nl2) obj;
        return Double.compare(this.a, c6396nl2.a) == 0 && this.b == c6396nl2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Measured(rtf=");
        sb.append(this.a);
        sb.append(", loadMs=");
        return AbstractC3708dj.i(this.b, ")", sb);
    }
}
