package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZH0 {
    public final String a;
    public final int b;
    public final String c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;

    public ZH0(int i, long j, long j2, String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = j;
        this.e = j2;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZH0)) {
            return false;
        }
        ZH0 zh0 = (ZH0) obj;
        return AbstractC2894ag3.b(this.a, zh0.a) && this.b == zh0.b && AbstractC2894ag3.b(this.c, zh0.c) && this.d == zh0.d && this.e == zh0.e && AbstractC2894ag3.b(this.f, zh0.f) && AbstractC2894ag3.b(this.g, zh0.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC9355yo2.d(PU1.b(this.e, PU1.b(this.d, AbstractC9355yo2.d(AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31), 31), this.f, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancelItem(tool=");
        sb.append(this.a);
        sb.append(", fate=");
        int i = this.b;
        if (i == 1) {
            str = "DONE";
        } else if (i == 2) {
            str = "STOPPED";
        } else if (i != 3) {
            str = i != 4 ? "null" : "NOT_DONE";
        } else {
            str = "UNKNOWN";
        }
        sb.append(str);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", endedAt=");
        sb.append(this.d);
        sb.append(", actedAt=");
        sb.append(this.e);
        sb.append(", family=");
        sb.append(this.f);
        sb.append(", target=");
        return NK.h(sb, this.g, ")");
    }
}
