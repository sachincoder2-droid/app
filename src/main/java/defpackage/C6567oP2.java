package defpackage;

/* JADX INFO: renamed from: oP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6567oP2 {
    public final int a;
    public final double b;
    public final double c;
    public final double d;

    public C6567oP2(int i, double d, double d2, double d3) {
        this.a = i;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6567oP2)) {
            return false;
        }
        C6567oP2 c6567oP2 = (C6567oP2) obj;
        return this.a == c6567oP2.a && Double.compare(this.b, c6567oP2.b) == 0 && Double.compare(this.c, c6567oP2.c) == 0 && Double.compare(this.d, c6567oP2.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + AbstractC7055qD2.h(this.c, AbstractC7055qD2.h(this.b, AbstractC0094Ax.C(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Band(kind=");
        int i = this.a;
        if (i != 1) {
            str = i != 2 ? "null" : "HIGH_SHELF";
        } else {
            str = "PEAK";
        }
        sb.append(str);
        sb.append(", hz=");
        sb.append(this.b);
        sb.append(", db=");
        sb.append(this.c);
        sb.append(", q=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
