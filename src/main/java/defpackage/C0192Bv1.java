package defpackage;

/* JADX INFO: renamed from: Bv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0192Bv1 {
    public static final C0192Bv1 d = new C0192Bv1(0.35f, 40, 12);
    public static final C0192Bv1 e = new C0192Bv1(0.3f, 32, 10);
    public final int a;
    public final int b;
    public final float c;

    public C0192Bv1(float f, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0192Bv1)) {
            return false;
        }
        C0192Bv1 c0192Bv1 = (C0192Bv1) obj;
        return this.a == c0192Bv1.a && this.b == c0192Bv1.b && Float.compare(this.c, c0192Bv1.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC7055qD2.i(AbstractC0707Gu0.q(2, AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31, false);
    }

    public final String toString() {
        return "OrbQuality(marchSteps=" + this.a + ", interiorSteps=" + this.b + ", octaves=2, chroma=false, renderScale=" + this.c + ")";
    }
}
