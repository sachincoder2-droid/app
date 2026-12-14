package defpackage;

/* JADX INFO: renamed from: Zt0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2678Zt0 {
    public final String a;
    public final boolean b;
    public final int c;

    public C2678Zt0(String str, int i, boolean z) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2678Zt0)) {
            return false;
        }
        C2678Zt0 c2678Zt0 = (C2678Zt0) obj;
        return AbstractC2894ag3.b(this.a, c2678Zt0.a) && this.b == c2678Zt0.b && this.c == c2678Zt0.c;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b);
        int i2 = this.c;
        return i + (i2 == 0 ? 0 : AbstractC0094Ax.C(i2));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Sub(id=");
        sb.append(this.a);
        sb.append(", online=");
        sb.append(this.b);
        sb.append(", refused=");
        int i = this.c;
        if (i != 1) {
            str = i != 2 ? "null" : "UNKNOWN";
        } else {
            str = "KEY";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
