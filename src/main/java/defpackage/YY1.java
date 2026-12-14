package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YY1 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public YY1(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YY1)) {
            return false;
        }
        YY1 yy1 = (YY1) obj;
        return this.a == yy1.a && AbstractC2894ag3.b(this.b, yy1.b) && AbstractC2894ag3.b(this.c, yy1.c) && AbstractC2894ag3.b(this.d, yy1.d);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Outcome(verdict=");
        int i = this.a;
        if (i == 1) {
            str = "DONE";
        } else if (i != 2) {
            str = i != 3 ? "null" : "SPOKEN";
        } else {
            str = "FAILED";
        }
        sb.append(str);
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", failedTool=");
        sb.append(this.c);
        sb.append(", failure=");
        return NK.h(sb, this.d, ")");
    }
}
