package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VI1 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;

    public VI1(int i, int i2, int i3, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI1)) {
            return false;
        }
        VI1 vi1 = (VI1) obj;
        return this.a == vi1.a && AbstractC2894ag3.b(this.b, vi1.b) && AbstractC2894ag3.b(this.c, vi1.c) && this.d == vi1.d && this.e == vi1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC0707Gu0.q(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Played(move=");
        sb.append(this.a);
        sb.append(", san=");
        sb.append(this.b);
        sb.append(", uci=");
        sb.append(this.c);
        sb.append(", captured=");
        sb.append(this.d);
        sb.append(", mover=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
