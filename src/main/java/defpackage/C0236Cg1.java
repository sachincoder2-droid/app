package defpackage;

/* JADX INFO: renamed from: Cg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0236Cg1 {
    public final int a;
    public final long b;
    public final long c;

    public C0236Cg1(int i, long j, long j2) {
        this.a = i;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0236Cg1)) {
            return false;
        }
        C0236Cg1 c0236Cg1 = (C0236Cg1) obj;
        return this.a == c0236Cg1.a && this.b == c0236Cg1.b && this.c == c0236Cg1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchLimits(maxDepth=");
        sb.append(this.a);
        sb.append(", timeMs=");
        sb.append(this.b);
        sb.append(", nodes=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
