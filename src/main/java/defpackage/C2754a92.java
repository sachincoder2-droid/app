package defpackage;

/* JADX INFO: renamed from: a92, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2754a92 {
    public final long a;
    public final String b;
    public final int c;
    public final long d;

    public C2754a92(int i, long j, long j2, String str) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2754a92)) {
            return false;
        }
        C2754a92 c2754a92 = (C2754a92) obj;
        return this.a == c2754a92.a && AbstractC2894ag3.b(this.b, c2754a92.b) && this.c == c2754a92.c && this.d == c2754a92.d;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        return Long.hashCode(this.d) + AbstractC0707Gu0.q(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Deadline(ms=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(this.b);
        sb.append(", killsInRow=");
        sb.append(this.c);
        sb.append(", lastAnsweredMs=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }

    public /* synthetic */ C2754a92(long j, String str) {
        this(0, j, 0L, str);
    }
}
