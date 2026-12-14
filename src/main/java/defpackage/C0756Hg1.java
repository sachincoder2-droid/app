package defpackage;

/* JADX INFO: renamed from: Hg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0756Hg1 {
    public final int a;
    public final String b;
    public final String c;

    public C0756Hg1(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0756Hg1)) {
            return false;
        }
        C0756Hg1 c0756Hg1 = (C0756Hg1) obj;
        return this.a == c0756Hg1.a && AbstractC2894ag3.b(this.b, c0756Hg1.b) && AbstractC2894ag3.b(this.c, c0756Hg1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Miss(kind=");
        int i = this.a;
        if (i == 1) {
            str = "INSTALL";
        } else if (i != 2) {
            str = i != 3 ? "null" : "HER_NAME";
        } else {
            str = "HER_VOICE";
        }
        sb.append(str);
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", nudge=");
        return NK.h(sb, this.c, ")");
    }
}
