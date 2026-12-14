package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HQ1 {
    public final long a;
    public final long b;
    public final long c;

    public HQ1(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HQ1)) {
            return false;
        }
        HQ1 hq1 = (HQ1) obj;
        return this.a == hq1.a && this.b == hq1.b && this.c == hq1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mark(turn=");
        sb.append(this.a);
        sb.append(", spokenAt=");
        sb.append(this.b);
        sb.append(", typedAt=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
