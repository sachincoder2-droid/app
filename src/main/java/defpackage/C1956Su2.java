package defpackage;

/* JADX INFO: renamed from: Su2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1956Su2 extends AbstractC4624h83 {
    public final int b;
    public final long c;

    public C1956Su2(int i, long j) {
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1956Su2)) {
            return false;
        }
        C1956Su2 c1956Su2 = (C1956Su2) obj;
        return this.b == c1956Su2.b && this.c == c1956Su2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Integer.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AllAcked(count=");
        sb.append(this.b);
        sb.append(", bytes=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
