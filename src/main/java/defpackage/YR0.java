package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YR0 {
    public final int a;
    public final int b;
    public final int c;
    public final FT0 d;
    public final C8720wS0 e;

    public YR0(int i, int i2, int i3, FT0 ft0, C8720wS0 c8720wS0) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = ft0;
        this.e = c8720wS0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YR0)) {
            return false;
        }
        YR0 yr0 = (YR0) obj;
        return this.a == yr0.a && this.b == yr0.b && this.c == yr0.c && AbstractC2894ag3.b(this.d, yr0.d) && AbstractC2894ag3.b(this.e, yr0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "Option(token=" + this.a + ", from=" + this.b + ", to=" + this.c + ", after=" + this.d + ", played=" + this.e + ")";
    }
}
