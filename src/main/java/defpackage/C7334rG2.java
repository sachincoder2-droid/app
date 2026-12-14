package defpackage;

/* JADX INFO: renamed from: rG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7334rG2 {
    public final ZA2 a;
    public final ZA2 b;
    public final ZA2 c;
    public final ZA2 d;
    public final ZA2 e;
    public final ZA2 f;
    public final ZA2 g;
    public final ZA2 h;
    public final ZA2 i;
    public final ZA2 j;
    public final ZA2 k;
    public final ZA2 l;
    public final ZA2 m;
    public final ZA2 n;
    public final ZA2 o;

    public C7334rG2(ZA2 za2, ZA2 za3, ZA2 za4, ZA2 za5, ZA2 za6, ZA2 za7, ZA2 za8, ZA2 za9, ZA2 za10, ZA2 za11, ZA2 za12, ZA2 za13, ZA2 za14, ZA2 za15, ZA2 za16) {
        this.a = za2;
        this.b = za3;
        this.c = za4;
        this.d = za5;
        this.e = za6;
        this.f = za7;
        this.g = za8;
        this.h = za9;
        this.i = za10;
        this.j = za11;
        this.k = za12;
        this.l = za13;
        this.m = za14;
        this.n = za15;
        this.o = za16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7334rG2)) {
            return false;
        }
        C7334rG2 c7334rG2 = (C7334rG2) obj;
        return AbstractC2894ag3.b(this.a, c7334rG2.a) && AbstractC2894ag3.b(this.b, c7334rG2.b) && AbstractC2894ag3.b(this.c, c7334rG2.c) && AbstractC2894ag3.b(this.d, c7334rG2.d) && AbstractC2894ag3.b(this.e, c7334rG2.e) && AbstractC2894ag3.b(this.f, c7334rG2.f) && AbstractC2894ag3.b(this.g, c7334rG2.g) && AbstractC2894ag3.b(this.h, c7334rG2.h) && AbstractC2894ag3.b(this.i, c7334rG2.i) && AbstractC2894ag3.b(this.j, c7334rG2.j) && AbstractC2894ag3.b(this.k, c7334rG2.k) && AbstractC2894ag3.b(this.l, c7334rG2.l) && AbstractC2894ag3.b(this.m, c7334rG2.m) && AbstractC2894ag3.b(this.n, c7334rG2.n) && AbstractC2894ag3.b(this.o, c7334rG2.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Typography(displayLarge=" + this.a + ", displayMedium=" + this.b + ",displaySmall=" + this.c + ", headlineLarge=" + this.d + ", headlineMedium=" + this.e + ", headlineSmall=" + this.f + ", titleLarge=" + this.g + ", titleMedium=" + this.h + ", titleSmall=" + this.i + ", bodyLarge=" + this.j + ", bodyMedium=" + this.k + ", bodySmall=" + this.l + ", labelLarge=" + this.m + ", labelMedium=" + this.n + ", labelSmall=" + this.o + ')';
    }
}
