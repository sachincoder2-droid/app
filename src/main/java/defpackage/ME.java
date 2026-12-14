package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ME {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final long g;

    public ME(int i, int i2, int i3, int i4, int i5, String str, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = str;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ME)) {
            return false;
        }
        ME me = (ME) obj;
        return this.a == me.a && this.b == me.b && this.c == me.c && this.d == me.d && this.e == me.e && AbstractC2894ag3.b(this.f, me.f) && this.g == me.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.e, AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, AbstractC0094Ax.C(this.a) * 31, 31), 31), 31), 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GameEnd(status=");
        sb.append(AbstractC1258Mc0.q(this.a));
        sb.append(", winner=");
        sb.append(this.b);
        sb.append(", userColour=");
        sb.append(this.c);
        sb.append(", ratingBefore=");
        sb.append(this.d);
        sb.append(", ratingAfter=");
        sb.append(this.e);
        sb.append(", result=");
        sb.append(this.f);
        sb.append(", gameId=");
        return AbstractC3708dj.i(this.g, ")", sb);
    }
}
