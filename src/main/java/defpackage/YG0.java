package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YG0 {
    public final long a;
    public final long b;
    public final String c;

    public YG0(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YG0)) {
            return false;
        }
        YG0 yg0 = (YG0) obj;
        return this.a == yg0.a && this.b == yg0.b && AbstractC2894ag3.b(this.c, yg0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(exitAt=");
        sb.append(this.a);
        sb.append(", until=");
        sb.append(this.b);
        sb.append(", kind=");
        return NK.h(sb, this.c, ")");
    }
}
