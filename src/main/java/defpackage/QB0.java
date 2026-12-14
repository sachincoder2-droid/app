package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QB0 {
    public final String a;
    public final long b;
    public final long c;

    public QB0(long j, long j2, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QB0)) {
            return false;
        }
        QB0 qb0 = (QB0) obj;
        return AbstractC2894ag3.b(this.a, qb0.a) && this.b == qb0.b && this.c == qb0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(key=");
        sb.append(this.a);
        sb.append(", turn=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
