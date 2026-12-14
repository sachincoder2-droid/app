package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZO0 {
    public final int a;
    public final XO0 b;
    public final long c;
    public final XO0 d;
    public final boolean e;

    public ZO0(int i, XO0 xo0, long j, XO0 xo1, boolean z, int i2) {
        j = (i2 & 4) != 0 ? 0L : j;
        xo1 = (i2 & 8) != 0 ? null : xo1;
        z = (i2 & 16) != 0 ? false : z;
        this.a = i;
        this.b = xo0;
        this.c = j;
        this.d = xo1;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZO0)) {
            return false;
        }
        ZO0 zo0 = (ZO0) obj;
        return this.a == zo0.a && this.b == zo0.b && this.c == zo0.c && this.d == zo0.d && this.e == zo0.e;
    }

    public final int hashCode() {
        int iB = PU1.b(this.c, (this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31)) * 31, 31);
        XO0 xo0 = this.d;
        return Boolean.hashCode(this.e) + ((iB + (xo0 == null ? 0 : xo0.hashCode())) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Step(kind=");
        int i = this.a;
        if (i == 1) {
            str = "WAIT";
        } else if (i != 2) {
            str = i != 3 ? "null" : "GIVE_UP";
        } else {
            str = "SWITCH";
        }
        sb.append(str);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", waitMs=");
        sb.append(this.c);
        sb.append(", to=");
        sb.append(this.d);
        sb.append(", again=");
        return PU1.e(sb, this.e, ")");
    }
}
