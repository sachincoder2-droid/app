package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DC2 {
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;

    public DC2(int i, int i2, int i3, long j, String str) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DC2)) {
            return false;
        }
        DC2 dc2 = (DC2) obj;
        return AbstractC2894ag3.b(this.a, dc2.a) && this.b == dc2.b && this.c == dc2.c && this.d == dc2.d && this.e == dc2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC0707Gu0.q(this.d, PU1.b(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Use(name=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        sb.append(", lastUsedAt=");
        sb.append(this.c);
        sb.append(", gatewayCount=");
        sb.append(this.d);
        sb.append(", failCount=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
