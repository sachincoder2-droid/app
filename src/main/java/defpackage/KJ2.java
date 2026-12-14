package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KJ2 {
    public final long a;
    public final long b;
    public final String c;

    public KJ2(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KJ2)) {
            return false;
        }
        KJ2 kj2 = (KJ2) obj;
        return this.a == kj2.a && this.b == kj2.b && AbstractC2894ag3.b(this.c, kj2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", summary=");
        return NK.h(sb, this.c, ")");
    }
}
