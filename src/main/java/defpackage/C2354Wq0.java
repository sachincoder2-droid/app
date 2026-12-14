package defpackage;

/* JADX INFO: renamed from: Wq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2354Wq0 {
    public final String a;
    public final String b;
    public final double c;
    public final double d;
    public final long e;

    public C2354Wq0(String str, String str2, double d, double d2, long j) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = d2;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2354Wq0)) {
            return false;
        }
        C2354Wq0 c2354Wq0 = (C2354Wq0) obj;
        return AbstractC2894ag3.b(this.a, c2354Wq0.a) && AbstractC2894ag3.b(this.b, c2354Wq0.b) && Double.compare(this.c, c2354Wq0.c) == 0 && Double.compare(this.d, c2354Wq0.d) == 0 && this.e == c2354Wq0.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC7055qD2.h(this.d, AbstractC7055qD2.h(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Holding(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", qty=");
        sb.append(this.c);
        sb.append(", avgPrice=");
        sb.append(this.d);
        sb.append(", addedAt=");
        return AbstractC3708dj.i(this.e, ")", sb);
    }
}
