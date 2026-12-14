package defpackage;

/* JADX INFO: renamed from: lg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5836lg1 {
    public final long a;
    public final long b;
    public final long c;

    public C5836lg1(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5836lg1)) {
            return false;
        }
        C5836lg1 c5836lg1 = (C5836lg1) obj;
        return this.a == c5836lg1.a && this.b == c5836lg1.b && this.c == c5836lg1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Run(from=");
        sb.append(this.a);
        sb.append(", to=");
        sb.append(this.b);
        sb.append(", longestPauseMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
