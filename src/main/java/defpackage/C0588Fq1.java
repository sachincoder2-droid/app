package defpackage;

/* JADX INFO: renamed from: Fq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0588Fq1 extends W73 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;

    public C0588Fq1(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
    }

    @Override // defpackage.W73
    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0588Fq1)) {
            return false;
        }
        C0588Fq1 c0588Fq1 = (C0588Fq1) obj;
        return this.a == c0588Fq1.a && AbstractC2894ag3.b(this.b, c0588Fq1.b) && AbstractC2894ag3.b(this.c, c0588Fq1.c) && this.d == c0588Fq1.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        if (i != 1) {
            str = i != 2 ? "null" : "UNSURE";
        } else {
            str = "NO_NAME";
        }
        sb.append(str);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", trigger=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
