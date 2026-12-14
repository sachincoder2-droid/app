package defpackage;

/* JADX INFO: renamed from: Lg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1172Lg1 {
    public final WD0 a;
    public final String b;
    public final int c;
    public final String d;
    public final int e;
    public final String f;
    public final Long g;

    public C1172Lg1(WD0 wd0, String str, int i, String str2, int i2, String str3, Long l) {
        this.a = wd0;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = i2;
        this.f = str3;
        this.g = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1172Lg1)) {
            return false;
        }
        C1172Lg1 c1172Lg1 = (C1172Lg1) obj;
        return this.a == c1172Lg1.a && AbstractC2894ag3.b(this.b, c1172Lg1.b) && this.c == c1172Lg1.c && AbstractC2894ag3.b(this.d, c1172Lg1.d) && this.e == c1172Lg1.e && AbstractC2894ag3.b(this.f, c1172Lg1.f) && AbstractC2894ag3.b(this.g, c1172Lg1.g);
    }

    public final int hashCode() {
        int iJ = AbstractC0707Gu0.j(this.e, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31), 31);
        String str = this.f;
        int iHashCode = (iJ + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.g;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Outcome(end=");
        sb.append(this.a);
        sb.append(", report=");
        sb.append(this.b);
        sb.append(", toolCalls=");
        sb.append(this.c);
        sb.append(", task=");
        sb.append(this.d);
        sb.append(", kind=");
        int i = this.e;
        if (i == 1) {
            str = "PLAIN";
        } else if (i != 2) {
            str = i != 3 ? "null" : "TERMUX";
        } else {
            str = "PLAYBOOK";
        }
        sb.append(str);
        sb.append(", skill=");
        sb.append(this.f);
        sb.append(", resetAtMs=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
