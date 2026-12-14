package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TU1 implements UU1 {
    public final long a;
    public final int b;

    public TU1(int i, long j) {
        this.a = j;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TU1)) {
            return false;
        }
        TU1 tu1 = (TU1) obj;
        return this.a == tu1.a && this.b == tu1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Timed(startedAt=");
        sb.append(this.a);
        sb.append(", durationMs=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
