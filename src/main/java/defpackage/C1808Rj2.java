package defpackage;

/* JADX INFO: renamed from: Rj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1808Rj2 {
    public final int a;
    public final String b;
    public final C1912Sj2 c;
    public final String d;

    public /* synthetic */ C1808Rj2(int i, int i2, String str, String str2) {
        this(i, str, (C1912Sj2) null, (i2 & 8) != 0 ? null : str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1808Rj2)) {
            return false;
        }
        C1808Rj2 c1808Rj2 = (C1808Rj2) obj;
        return this.a == c1808Rj2.a && AbstractC2894ag3.b(this.b, c1808Rj2.b) && AbstractC2894ag3.b(this.c, c1808Rj2.c) && AbstractC2894ag3.b(this.d, c1808Rj2.d);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
        C1912Sj2 c1912Sj2 = this.c;
        int iHashCode = (iD + (c1912Sj2 == null ? 0 : c1912Sj2.hashCode())) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Judgement(outcome=");
        int i = this.a;
        if (i == 1) {
            str = "ACCEPT";
        } else if (i != 2) {
            str = i != 3 ? "null" : "REJECT";
        } else {
            str = "HOLD";
        }
        sb.append(str);
        sb.append(", role=");
        sb.append(this.b);
        sb.append(", tieWith=");
        sb.append(this.c);
        sb.append(", holdFor=");
        return NK.h(sb, this.d, ")");
    }

    public C1808Rj2(int i, String str, C1912Sj2 c1912Sj2, String str2) {
        this.a = i;
        this.b = str;
        this.c = c1912Sj2;
        this.d = str2;
    }
}
