package defpackage;

/* JADX INFO: renamed from: Lf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1168Lf1 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;

    public C1168Lf1(long j, String str, String str2, String str3, String str4, boolean z, int i) {
        j = (i & 1) != 0 ? 0L : j;
        str4 = (i & 16) != 0 ? "" : str4;
        z = (i & 32) != 0 ? false : z;
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1168Lf1)) {
            return false;
        }
        C1168Lf1 c1168Lf1 = (C1168Lf1) obj;
        return this.a == c1168Lf1.a && AbstractC2894ag3.b(this.b, c1168Lf1.b) && AbstractC2894ag3.b(this.c, c1168Lf1.c) && AbstractC2894ag3.b(this.d, c1168Lf1.d) && AbstractC2894ag3.b(this.e, c1168Lf1.e) && this.f == c1168Lf1.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageTemplate(id=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", subject=");
        sb.append(this.e);
        sb.append(", builtIn=");
        return PU1.e(sb, this.f, ")");
    }
}
