package defpackage;

/* JADX INFO: renamed from: Hn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0784Hn1 {
    public final int a;
    public final String b;
    public final String c;

    public C0784Hn1(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0784Hn1)) {
            return false;
        }
        C0784Hn1 c0784Hn1 = (C0784Hn1) obj;
        return this.a == c0784Hn1.a && AbstractC2894ag3.b(this.b, c0784Hn1.b) && AbstractC2894ag3.b(this.c, c0784Hn1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Decision(outcome=");
        int i = this.a;
        if (i == 1) {
            str = "NOT_HELD";
        } else if (i == 2) {
            str = "HEARD";
        } else if (i != 3) {
            str = i != 4 ? "null" : "REFUSED";
        } else {
            str = "RELATED";
        }
        sb.append(str);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", heard=");
        return NK.h(sb, this.c, ")");
    }
}
