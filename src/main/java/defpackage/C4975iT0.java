package defpackage;

/* JADX INFO: renamed from: iT0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4975iT0 extends AbstractC9331yi3 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final C4513gj1 e;
    public final String f;
    public final C8720wS0 g;
    public final boolean h;
    public final FT0 i;

    public C4975iT0(String str, int i, String str2, String str3, C4513gj1 c4513gj1, String str4, C8720wS0 c8720wS0, boolean z, FT0 ft0) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c4513gj1;
        this.f = str4;
        this.g = c8720wS0;
        this.h = z;
        this.i = ft0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4975iT0)) {
            return false;
        }
        C4975iT0 c4975iT0 = (C4975iT0) obj;
        return AbstractC2894ag3.b(this.a, c4975iT0.a) && this.b == c4975iT0.b && AbstractC2894ag3.b(this.c, c4975iT0.c) && AbstractC2894ag3.b(this.d, c4975iT0.d) && AbstractC2894ag3.b(this.e, c4975iT0.e) && AbstractC2894ag3.b(this.f, c4975iT0.f) && AbstractC2894ag3.b(this.g, c4975iT0.g) && this.h == c4975iT0.h && AbstractC2894ag3.b(this.i, c4975iT0.i);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
        C4513gj1 c4513gj1 = this.e;
        return this.i.hashCode() + AbstractC7055qD2.i((this.g.hashCode() + AbstractC9355yo2.d((iD + (c4513gj1 == null ? 0 : c4513gj1.hashCode())) * 31, this.f, 31)) * 31, 31, this.h);
    }

    public final String toString() {
        return "Ready(roomId=" + this.a + ", seq=" + this.b + ", moveJson=" + this.c + ", hash=" + this.d + ", end=" + this.e + ", turn=" + this.f + ", played=" + this.g + ", byMaya=" + this.h + ", after=" + this.i + ")";
    }
}
