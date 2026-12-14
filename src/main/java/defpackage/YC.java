package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YC {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public YC(String str, String str2, String str3, String str4, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YC)) {
            return false;
        }
        YC yc = (YC) obj;
        return AbstractC2894ag3.b(this.a, yc.a) && AbstractC2894ag3.b(this.b, yc.b) && AbstractC2894ag3.b(this.c, yc.c) && AbstractC2894ag3.b(this.d, yc.d) && this.e == yc.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogSkill(name=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", file=");
        sb.append(this.c);
        sb.append(", updated=");
        sb.append(this.d);
        sb.append(", seed=");
        return PU1.e(sb, this.e, ")");
    }
}
