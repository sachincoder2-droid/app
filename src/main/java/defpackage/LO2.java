package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LO2 {
    public final long a;
    public final long b;
    public final boolean c;

    public LO2(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LO2)) {
            return false;
        }
        LO2 lo2 = (LO2) obj;
        return this.a == lo2.a && this.b == lo2.b && this.c == lo2.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sent(turn=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", went=");
        return PU1.e(sb, this.c, ")");
    }
}
