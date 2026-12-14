package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ML0 extends WL0 {
    public final long a;
    public final long b;
    public final long c;

    public ML0(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ML0)) {
            return false;
        }
        ML0 ml0 = (ML0) obj;
        return this.a == ml0.a && this.b == ml0.b && this.c == ml0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Allowed(grantedMs=");
        sb.append(this.a);
        sb.append(", remainingMs=");
        sb.append(this.b);
        sb.append(", renewDelayMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
