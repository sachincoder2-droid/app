package defpackage;

/* JADX INFO: renamed from: nH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6267nH2 {
    public final long a;
    public final long b;
    public final long c;

    public C6267nH2(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6267nH2)) {
            return false;
        }
        C6267nH2 c6267nH2 = (C6267nH2) obj;
        return this.a == c6267nH2.a && this.b == c6267nH2.b && this.c == c6267nH2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ask(taskId=");
        sb.append(this.a);
        sb.append(", turnMark=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
