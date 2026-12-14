package defpackage;

/* JADX INFO: renamed from: dz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3773dz1 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public C3773dz1(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean c() {
        return this.a >= 0.0f && this.b >= 0.0f && this.c <= 1.0f && this.d <= 1.0f && b() >= 0.2f && a() >= 0.2f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3773dz1)) {
            return false;
        }
        C3773dz1 c3773dz1 = (C3773dz1) obj;
        return Float.compare(this.a, c3773dz1.a) == 0 && Float.compare(this.b, c3773dz1.b) == 0 && Float.compare(this.c, c3773dz1.c) == 0 && Float.compare(this.d, c3773dz1.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Grid(left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ")";
    }
}
