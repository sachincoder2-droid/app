package defpackage;

/* JADX INFO: renamed from: f62, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4077f62 {
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;

    public C4077f62(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4077f62)) {
            return false;
        }
        C4077f62 c4077f62 = (C4077f62) obj;
        return this.a == c4077f62.a && this.b == c4077f62.b && this.c == c4077f62.c && AbstractC2894ag3.b(this.d, c4077f62.d) && this.e == c4077f62.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Quad(android=");
        sb.append(this.a);
        sb.append(", monthly=");
        sb.append(this.b);
        sb.append(", quarterly=");
        sb.append(this.c);
        sb.append(", buyUrl=");
        sb.append(this.d);
        sb.append(", lifetime=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
