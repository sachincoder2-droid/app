package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AI {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final String g;
    public final String h;

    public AI(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = str;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AI)) {
            return false;
        }
        AI ai = (AI) obj;
        return this.a == ai.a && this.b == ai.b && this.c == ai.c && this.d == ai.d && this.e == ai.e && this.f == ai.f && AbstractC2894ag3.b(this.g, ai.g) && AbstractC2894ag3.b(this.h, ai.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.f, AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Described(pieceType=");
        sb.append(this.a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", to=");
        sb.append(this.c);
        sb.append(", captured=");
        sb.append(this.d);
        sb.append(", promo=");
        sb.append(this.e);
        sb.append(", castle=");
        sb.append(this.f);
        sb.append(", san=");
        sb.append(this.g);
        sb.append(", uci=");
        return NK.h(sb, this.h, ")");
    }
}
