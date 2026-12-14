package defpackage;

/* JADX INFO: renamed from: zr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9632zr {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public C9632zr(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final C9632zr a(C9632zr c9632zr) {
        return new C9632zr(Math.max(this.a, c9632zr.a), Math.max(this.b, c9632zr.b), Math.min(this.c, c9632zr.c), Math.min(this.d, c9632zr.d));
    }

    public final boolean b(int i, int i2) {
        return i <= this.c && this.a <= i && i2 <= this.d && this.b <= i2;
    }

    public final long c() {
        return ((long) g()) * ((long) f());
    }

    public final int d() {
        return (this.a + this.c) / 2;
    }

    public final int e() {
        return (this.b + this.d) / 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9632zr)) {
            return false;
        }
        C9632zr c9632zr = (C9632zr) obj;
        return this.a == c9632zr.a && this.b == c9632zr.b && this.c == c9632zr.c && this.d == c9632zr.d;
    }

    public final int f() {
        int i = this.d - this.b;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final int g() {
        int i = this.c - this.a;
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public final boolean h(C9632zr c9632zr) {
        return this.a < c9632zr.c && this.c > c9632zr.a && this.b < c9632zr.d && this.d > c9632zr.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i() {
        return g() <= 0 || f() <= 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Box(left=");
        sb.append(this.a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
