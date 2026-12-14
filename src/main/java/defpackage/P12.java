package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P12 {
    public final String a;
    public final String b;
    public final String c;

    public P12(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        boolean zO = AbstractC8011tn2.o(str);
        String str2 = this.b;
        if (zO) {
            str = str2;
        }
        sb.append(str);
        String str3 = this.c;
        if (!AbstractC8011tn2.o(str3)) {
            sb.append(" — ");
            sb.append(str3);
        }
        if (!AbstractC8011tn2.o(str2)) {
            sb.append(" [");
            sb.append(str2);
            sb.append("]");
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P12)) {
            return false;
        }
        P12 p12 = (P12) obj;
        return AbstractC2894ag3.b(this.a, p12.a) && AbstractC2894ag3.b(this.b, p12.b) && AbstractC2894ag3.b(this.c, p12.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(title=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", snippet=");
        return NK.h(sb, this.c, ")");
    }
}
