package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZQ2 {
    public final long a;
    public final YQ2 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final boolean i;
    public final long j;

    public ZQ2(long j, YQ2 yq2, String str, String str2, String str3, String str4, long j2, long j3, boolean z, long j4) {
        this.a = j;
        this.b = yq2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = j2;
        this.h = j3;
        this.i = z;
        this.j = j4;
    }

    public static ZQ2 a(ZQ2 zq2, long j, long j2, int i) {
        return new ZQ2((i & 1) != 0 ? zq2.a : j, zq2.b, zq2.c, zq2.d, zq2.e, zq2.f, zq2.g, zq2.h, zq2.i, (i & 512) != 0 ? zq2.j : j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZQ2)) {
            return false;
        }
        ZQ2 zq2 = (ZQ2) obj;
        return this.a == zq2.a && this.b == zq2.b && AbstractC2894ag3.b(this.c, zq2.c) && AbstractC2894ag3.b(this.d, zq2.d) && AbstractC2894ag3.b(this.e, zq2.e) && AbstractC2894ag3.b(this.f, zq2.f) && this.g == zq2.g && this.h == zq2.h && this.i == zq2.i && this.j == zq2.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + AbstractC7055qD2.i(PU1.b(this.h, PU1.b(this.g, AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, this.c, 31), this.d, 31), this.e, 31), this.f, 31), 31), 31), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Watch(id=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", what=");
        sb.append(this.c);
        sb.append(", needle=");
        sb.append(this.d);
        sb.append(", app=");
        sb.append(this.e);
        sb.append(", say=");
        sb.append(this.f);
        sb.append(", createdAt=");
        sb.append(this.g);
        sb.append(", expiresAt=");
        sb.append(this.h);
        sb.append(", once=");
        sb.append(this.i);
        sb.append(", firedAt=");
        return AbstractC3708dj.i(this.j, ")", sb);
    }
}
