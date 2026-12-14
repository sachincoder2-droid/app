package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class S82 {
    public final R82 a;
    public final boolean b;
    public final long c;
    public final long d;

    public S82(R82 r82, boolean z, long j, long j2) {
        this.a = r82;
        this.b = z;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S82)) {
            return false;
        }
        S82 s82 = (S82) obj;
        return this.a == s82.a && this.b == s82.b && this.c == s82.c && this.d == s82.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + PU1.b(this.c, AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Staged(setting=");
        sb.append(this.a);
        sb.append(", on=");
        sb.append(this.b);
        sb.append(", turn=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
