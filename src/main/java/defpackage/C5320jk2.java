package defpackage;

/* JADX INFO: renamed from: jk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5320jk2 {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e = "PageSpeed Insights (mobile, lab)";

    public C5320jk2(Integer num, String str, String str2, String str3) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5320jk2)) {
            return false;
        }
        C5320jk2 c5320jk2 = (C5320jk2) obj;
        return AbstractC2894ag3.b(this.a, c5320jk2.a) && AbstractC2894ag3.b(this.b, c5320jk2.b) && AbstractC2894ag3.b(this.c, c5320jk2.c) && AbstractC2894ag3.b(this.d, c5320jk2.d) && AbstractC2894ag3.b(this.e, c5320jk2.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.e.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC9355yo2.d((num == null ? 0 : num.hashCode()) * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpeedFacts(performanceScore=");
        sb.append(this.a);
        sb.append(", lcp=");
        sb.append(this.b);
        sb.append(", cls=");
        sb.append(this.c);
        sb.append(", tbt=");
        sb.append(this.d);
        sb.append(", source=");
        return NK.h(sb, this.e, ")");
    }
}
