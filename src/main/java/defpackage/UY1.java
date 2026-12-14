package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UY1 {
    public final long a;
    public final int b;
    public final String c;
    public final Long d;
    public final long e;

    public UY1(long j, int i, String str, Long l, long j2) {
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = l;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UY1)) {
            return false;
        }
        UY1 uy1 = (UY1) obj;
        return this.a == uy1.a && this.b == uy1.b && AbstractC2894ag3.b(this.c, uy1.c) && AbstractC2894ag3.b(this.d, uy1.d) && this.e == uy1.e;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0707Gu0.j(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31);
        Long l = this.d;
        return Long.hashCode(this.e) + ((iD + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Job(id=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        if (i == 1) {
            str = "REMINDER";
        } else if (i != 2) {
            str = i != 3 ? "null" : "WAKEUP";
        } else {
            str = "TASK";
        }
        sb.append(str);
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", nextAt=");
        sb.append(this.d);
        sb.append(", repeatMinutes=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
