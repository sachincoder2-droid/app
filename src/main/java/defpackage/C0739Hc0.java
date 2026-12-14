package defpackage;

/* JADX INFO: renamed from: Hc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0739Hc0 {
    public final long a;
    public final int b;
    public final long c;
    public final long d;

    public C0739Hc0(int i, long j, long j2, long j3) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0739Hc0)) {
            return false;
        }
        C0739Hc0 c0739Hc0 = (C0739Hc0) obj;
        return this.a == c0739Hc0.a && this.b == c0739Hc0.b && this.c == c0739Hc0.c && this.d == c0739Hc0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + PU1.b(this.c, AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileLimits(maxBytes=");
        sb.append(this.a);
        sb.append(", chunkBytes=");
        sb.append(this.b);
        sb.append(", ttlSec=");
        sb.append(this.c);
        sb.append(", userQuotaBytes=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
