package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XG0 {
    public final int a;
    public final String b;

    public XG0(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XG0)) {
            return false;
        }
        XG0 xg0 = (XG0) obj;
        return this.a == xg0.a && AbstractC2894ag3.b(this.b, xg0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC0094Ax.C(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("How(kind=");
        int i = this.a;
        if (i == 1) {
            str = "SESSION";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NONE";
        } else {
            str = "NOTIFICATION";
        }
        sb.append(str);
        sb.append(", why=");
        return NK.h(sb, this.b, ")");
    }
}
