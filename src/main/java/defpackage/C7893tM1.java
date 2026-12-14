package defpackage;

/* JADX INFO: renamed from: tM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7893tM1 {
    public static final C7893tM1 k = new C7893tM1(-60.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final float j;

    public C7893tM1(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i, float f9) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
        this.i = i;
        this.j = f9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7893tM1)) {
            return false;
        }
        C7893tM1 c7893tM1 = (C7893tM1) obj;
        return Float.compare(this.a, c7893tM1.a) == 0 && Float.compare(this.b, c7893tM1.b) == 0 && Float.compare(this.c, c7893tM1.c) == 0 && Float.compare(this.d, c7893tM1.d) == 0 && Float.compare(this.e, c7893tM1.e) == 0 && Float.compare(this.f, c7893tM1.f) == 0 && Float.compare(this.g, c7893tM1.g) == 0 && Float.compare(this.h, c7893tM1.h) == 0 && this.i == c7893tM1.i && Float.compare(this.j, c7893tM1.j) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.j) + AbstractC0707Gu0.q(this.i, AbstractC1258Mc0.g(this.h, AbstractC1258Mc0.g(this.g, AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "ProsodyFeatures(rmsDb=" + this.a + ", snrDb=" + this.b + ", spectralTilt=" + this.c + ", f0MeanHz=" + this.d + ", f0RangeHz=" + this.e + ", f0StdHz=" + this.f + ", f0EndSlope=" + this.g + ", syllableRate=" + this.h + ", durationMs=" + this.i + ", voicedFraction=" + this.j + ")";
    }
}
