package defpackage;

/* JADX INFO: renamed from: Sa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1876Sa2 {
    public final boolean a;
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;
    public final boolean f;

    public C1876Sa2(int i, int i2, String str, String str2, boolean z, boolean z2, boolean z3) {
        str = (i2 & 2) != 0 ? "" : str;
        i = (i2 & 4) != 0 ? 0 : i;
        z2 = (i2 & 8) != 0 ? false : z2;
        str2 = (i2 & 16) != 0 ? "" : str2;
        z3 = (i2 & 32) != 0 ? false : z3;
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = z2;
        this.e = str2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1876Sa2)) {
            return false;
        }
        C1876Sa2 c1876Sa2 = (C1876Sa2) obj;
        return this.a == c1876Sa2.a && AbstractC2894ag3.b(this.b, c1876Sa2.b) && this.c == c1876Sa2.c && this.d == c1876Sa2.d && AbstractC2894ag3.b(this.e, c1876Sa2.e) && this.f == c1876Sa2.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(Boolean.hashCode(this.a) * 31, this.b, 31), 31), 31, this.d), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SitemapFacts(reachable=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", urlCount=");
        sb.append(this.c);
        sb.append(", isIndex=");
        sb.append(this.d);
        sb.append(", unreadable=");
        sb.append(this.e);
        sb.append(", truncated=");
        return PU1.e(sb, this.f, ")");
    }
}
