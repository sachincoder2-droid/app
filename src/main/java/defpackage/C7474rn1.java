package defpackage;

/* JADX INFO: renamed from: rn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7474rn1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C7474rn1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7474rn1)) {
            return false;
        }
        C7474rn1 c7474rn1 = (C7474rn1) obj;
        return AbstractC2894ag3.b(this.a, c7474rn1.a) && AbstractC2894ag3.b(this.b, c7474rn1.b) && AbstractC2894ag3.b(this.c, c7474rn1.c) && this.d == c7474rn1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NewsItem(title=");
        sb.append(this.a);
        sb.append(", publisher=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.c);
        sb.append(", publishedSec=");
        return AbstractC3708dj.i(this.d, ")", sb);
    }
}
