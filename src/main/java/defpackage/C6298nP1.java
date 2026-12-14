package defpackage;

/* JADX INFO: renamed from: nP1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6298nP1 {
    public static final C6298nP1 e = new C6298nP1(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C6298nP1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static C6298nP1 b(C6298nP1 c6298nP1, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = c6298nP1.a;
        }
        if ((i & 4) != 0) {
            f2 = c6298nP1.c;
        }
        if ((i & 8) != 0) {
            f3 = c6298nP1.d;
        }
        return new C6298nP1(f, c6298nP1.b, f2, f3);
    }

    public final boolean a(long j) {
        return C1935Sp1.e(j) >= this.a && C1935Sp1.e(j) < this.c && C1935Sp1.f(j) >= this.b && C1935Sp1.f(j) < this.d;
    }

    public final long c() {
        return R73.a((g() / 2.0f) + this.a, (d() / 2.0f) + this.b);
    }

    public final float d() {
        return this.d - this.b;
    }

    public final long e() {
        return AbstractC4986iW.a(g(), d());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6298nP1)) {
            return false;
        }
        C6298nP1 c6298nP1 = (C6298nP1) obj;
        return Float.compare(this.a, c6298nP1.a) == 0 && Float.compare(this.b, c6298nP1.b) == 0 && Float.compare(this.c, c6298nP1.c) == 0 && Float.compare(this.d, c6298nP1.d) == 0;
    }

    public final long f() {
        return R73.a(this.a, this.b);
    }

    public final float g() {
        return this.c - this.a;
    }

    public final C6298nP1 h(C6298nP1 c6298nP1) {
        return new C6298nP1(Math.max(this.a, c6298nP1.a), Math.max(this.b, c6298nP1.b), Math.min(this.c, c6298nP1.c), Math.min(this.d, c6298nP1.d));
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean i() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final boolean j(C6298nP1 c6298nP1) {
        return this.c > c6298nP1.a && c6298nP1.c > this.a && this.d > c6298nP1.b && c6298nP1.d > this.b;
    }

    public final C6298nP1 k(float f, float f2) {
        return new C6298nP1(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final C6298nP1 l(long j) {
        return new C6298nP1(C1935Sp1.e(j) + this.a, C1935Sp1.f(j) + this.b, C1935Sp1.e(j) + this.c, C1935Sp1.f(j) + this.d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + Ca3.d(this.a) + ", " + Ca3.d(this.b) + ", " + Ca3.d(this.c) + ", " + Ca3.d(this.d) + ')';
    }
}
