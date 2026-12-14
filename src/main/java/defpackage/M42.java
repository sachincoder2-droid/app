package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class M42 {
    public final int a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public /* synthetic */ M42(int i, int i2, String str, String str2, String str3) {
        this(i, 0L, (i2 & 2) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M42)) {
            return false;
        }
        M42 m42 = (M42) obj;
        return this.a == m42.a && AbstractC2894ag3.b(this.b, m42.b) && this.c == m42.c && AbstractC2894ag3.b(this.d, m42.d) && AbstractC2894ag3.b(this.e, m42.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC9355yo2.d(PU1.b(this.c, AbstractC9355yo2.d(AbstractC0094Ax.C(this.a) * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Ask(asked=");
        int i = this.a;
        if (i == 1) {
            str = "NO_TICKET";
        } else if (i != 2) {
            str = i != 3 ? "null" : "TOO_LATE";
        } else {
            str = "WILL_STOP";
        }
        sb.append(str);
        sb.append(", tool=");
        sb.append(this.b);
        sb.append(", pressedAt=");
        sb.append(this.c);
        sb.append(", family=");
        sb.append(this.d);
        sb.append(", target=");
        return NK.h(sb, this.e, ")");
    }

    public M42(int i, long j, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = str2;
        this.e = str3;
    }
}
