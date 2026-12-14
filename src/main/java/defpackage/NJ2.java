package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NJ2 {
    public final long a;
    public final long b;
    public final int c;
    public final boolean d;

    public NJ2(long j, long j2, int i, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NJ2)) {
            return false;
        }
        NJ2 nj2 = (NJ2) obj;
        return this.a == nj2.a && this.b == nj2.b && this.c == nj2.c && this.d == nj2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.q(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VadSegment(startMs=");
        sb.append(this.a);
        sb.append(", endMs=");
        sb.append(this.b);
        sb.append(", voicedMs=");
        sb.append(this.c);
        sb.append(", truncated=");
        return PU1.e(sb, this.d, ")");
    }
}
