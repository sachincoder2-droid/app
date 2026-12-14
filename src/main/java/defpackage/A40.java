package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A40 extends S53 {
    public final String c;
    public final int d;
    public final int e;
    public final int f;

    public A40(int i, int i2, int i3, String str) {
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A40)) {
            return false;
        }
        A40 a40 = (A40) obj;
        return AbstractC2894ag3.b(this.c, a40.c) && this.d == a40.d && this.e == a40.e && this.f == a40.f;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.f) + AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, this.c.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Applied(text=");
        sb.append(this.c);
        sb.append(", hits=");
        sb.append(this.d);
        sb.append(", line=");
        sb.append(this.e);
        sb.append(", how=");
        int i = this.f;
        if (i == 1) {
            str = "EXACT";
        } else if (i != 2) {
            str = i != 3 ? "null" : "UNESCAPED";
        } else {
            str = "WHITESPACE";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
