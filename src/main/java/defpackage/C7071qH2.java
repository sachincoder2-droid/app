package defpackage;

/* JADX INFO: renamed from: qH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7071qH2 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;

    public C7071qH2(int i, long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7071qH2)) {
            return false;
        }
        C7071qH2 c7071qH2 = (C7071qH2) obj;
        return this.a == c7071qH2.a && this.b == c7071qH2.b && this.c == c7071qH2.c && this.d == c7071qH2.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Clock(ageMs=");
        sb.append(this.a);
        sb.append(", seenWallMs=");
        sb.append(this.b);
        sb.append(", seenElapsedMs=");
        sb.append(this.c);
        sb.append(", bootCount=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
