package defpackage;

/* JADX INFO: renamed from: Zf2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2624Zf2 {
    public final int a;
    public final String b;
    public final Integer c;
    public final boolean d;

    public C2624Zf2(int i, String str, Integer num, boolean z) {
        this.a = i;
        this.b = str;
        this.c = num;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2624Zf2)) {
            return false;
        }
        C2624Zf2 c2624Zf2 = (C2624Zf2) obj;
        return this.a == c2624Zf2.a && AbstractC2894ag3.b(this.b, c2624Zf2.b) && AbstractC2894ag3.b(this.c, c2624Zf2.c) && this.d == c2624Zf2.d;
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((iD + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Result(kind=");
        int i = this.a;
        if (i == 1) {
            str = "WON";
        } else if (i == 2) {
            str = "LOST";
        } else if (i != 3) {
            str = i != 4 ? "null" : "ENDED";
        } else {
            str = "ABORTED";
        }
        sb.append(str);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", winnerSeat=");
        sb.append(this.c);
        sb.append(", fromRules=");
        return PU1.e(sb, this.d, ")");
    }
}
