package defpackage;

/* JADX INFO: renamed from: pl0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6930pl0 {
    public final long a;
    public final int b;
    public final int c;
    public final long d;

    public C6930pl0(int i, int i2, long j, long j2) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6930pl0)) {
            return false;
        }
        C6930pl0 c6930pl0 = (C6930pl0) obj;
        return this.a == c6930pl0.a && this.b == c6930pl0.b && this.c == c6930pl0.c && this.d == c6930pl0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Account(fromDay=");
        sb.append(this.a);
        sb.append(", tasks=");
        sb.append(this.b);
        sb.append(", turns=");
        sb.append(this.c);
        sb.append(", minutes=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
