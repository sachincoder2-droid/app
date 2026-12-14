package defpackage;

/* JADX INFO: renamed from: Hq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0796Hq1 {
    public final String a;
    public final boolean b;
    public final String c;
    public final boolean d;

    public C0796Hq1(String str, String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0796Hq1)) {
            return false;
        }
        C0796Hq1 c0796Hq1 = (C0796Hq1) obj;
        return AbstractC2894ag3.b(this.a, c0796Hq1.a) && this.b == c0796Hq1.b && AbstractC2894ag3.b(this.c, c0796Hq1.c) && this.d == c0796Hq1.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d(AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Who(userName=");
        sb.append(this.a);
        sb.append(", userFemale=");
        sb.append(this.b);
        sb.append(", assistantName=");
        sb.append(this.c);
        sb.append(", assistantFemale=");
        return PU1.e(sb, this.d, ")");
    }
}
