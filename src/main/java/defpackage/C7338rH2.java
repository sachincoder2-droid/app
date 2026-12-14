package defpackage;

/* JADX INFO: renamed from: rH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7338rH2 {
    public final long a;
    public final long b;
    public final int c;

    public C7338rH2(int i, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7338rH2)) {
            return false;
        }
        C7338rH2 c7338rH2 = (C7338rH2) obj;
        return this.a == c7338rH2.a && this.b == c7338rH2.b && this.c == c7338rH2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Now(wallMs=");
        sb.append(this.a);
        sb.append(", elapsedMs=");
        sb.append(this.b);
        sb.append(", bootCount=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
