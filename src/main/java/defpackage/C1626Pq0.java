package defpackage;

/* JADX INFO: renamed from: Pq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1626Pq0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C1626Pq0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1626Pq0)) {
            return false;
        }
        C1626Pq0 c1626Pq0 = (C1626Pq0) obj;
        return this.a == c1626Pq0.a && this.b == c1626Pq0.b && this.c == c1626Pq0.c && this.d == c1626Pq0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DateSpan(dayEnd=");
        sb.append(this.a);
        sb.append(", monthStart=");
        sb.append(this.b);
        sb.append(", monthEnd=");
        sb.append(this.c);
        sb.append(", yearEnd=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
