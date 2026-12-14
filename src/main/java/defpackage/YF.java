package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YF extends AbstractC4237fh3 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final C4513gj1 e;
    public final VI1 f;
    public final boolean g;
    public final C5850lj0 h;

    public YF(String str, int i, String str2, String str3, C4513gj1 c4513gj1, VI1 vi1, boolean z, C5850lj0 c5850lj0) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c4513gj1;
        this.f = vi1;
        this.g = z;
        this.h = c5850lj0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YF)) {
            return false;
        }
        YF yf = (YF) obj;
        return AbstractC2894ag3.b(this.a, yf.a) && this.b == yf.b && AbstractC2894ag3.b(this.c, yf.c) && AbstractC2894ag3.b(this.d, yf.d) && AbstractC2894ag3.b(this.e, yf.e) && AbstractC2894ag3.b(this.f, yf.f) && this.g == yf.g && AbstractC2894ag3.b(this.h, yf.h);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
        C4513gj1 c4513gj1 = this.e;
        return this.h.hashCode() + AbstractC7055qD2.i((this.f.hashCode() + ((iD + (c4513gj1 == null ? 0 : c4513gj1.hashCode())) * 31)) * 31, 31, this.g);
    }

    public final String toString() {
        return "Ready(roomId=" + this.a + ", seq=" + this.b + ", moveJson=" + this.c + ", hash=" + this.d + ", end=" + this.e + ", played=" + this.f + ", byMaya=" + this.g + ", after=" + this.h + ")";
    }
}
