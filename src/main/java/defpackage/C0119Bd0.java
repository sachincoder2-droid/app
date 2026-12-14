package defpackage;

/* JADX INFO: renamed from: Bd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0119Bd0 {
    public final int a;
    public final String b;
    public final String c;

    public C0119Bd0(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0119Bd0)) {
            return false;
        }
        C0119Bd0 c0119Bd0 = (C0119Bd0) obj;
        return this.a == c0119Bd0.a && AbstractC2894ag3.b(this.b, c0119Bd0.b) && AbstractC2894ag3.b(this.c, c0119Bd0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Finding(level=");
        int i = this.a;
        if (i == 1) {
            str = "GOOD";
        } else if (i != 2) {
            str = i != 3 ? "null" : "PROBLEM";
        } else {
            str = "WARN";
        }
        sb.append(str);
        sb.append(", area=");
        sb.append(this.b);
        sb.append(", text=");
        return NK.h(sb, this.c, ")");
    }
}
