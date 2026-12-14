package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LE1 {
    public final int a;
    public final long b;
    public final boolean c;

    public LE1(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LE1)) {
            return false;
        }
        LE1 le1 = (LE1) obj;
        return this.a == le1.a && this.b == le1.b && this.c == le1.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + PU1.b(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PlanSeen(kind=");
        int i = this.a;
        if (i == 1) {
            str = "HELD";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NONE";
        } else {
            str = "ENDED";
        }
        sb.append(str);
        sb.append(", untilMs=");
        sb.append(this.b);
        sb.append(", gift=");
        return PU1.e(sb, this.c, ")");
    }
}
