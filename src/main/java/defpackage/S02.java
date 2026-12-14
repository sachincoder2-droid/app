package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class S02 {
    public final int a;
    public final C9632zr b;
    public final int c;
    public final boolean d;
    public final boolean e;

    public S02(int i, C9632zr c9632zr, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = c9632zr;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S02)) {
            return false;
        }
        S02 s02 = (S02) obj;
        return this.a == s02.a && AbstractC2894ag3.b(this.b, s02.b) && this.c == s02.c && this.d == s02.d && this.e == s02.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC7055qD2.i(AbstractC0707Gu0.j(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31, this.d);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Target(order=");
        sb.append(this.a);
        sb.append(", box=");
        sb.append(this.b);
        sb.append(", axis=");
        int i = this.c;
        if (i == 1) {
            str = "VERTICAL";
        } else if (i != 2) {
            str = i != 3 ? "null" : "UNKNOWN";
        } else {
            str = "HORIZONTAL";
        }
        sb.append(str);
        sb.append(", canForward=");
        sb.append(this.d);
        sb.append(", canBackward=");
        return PU1.e(sb, this.e, ")");
    }
}
