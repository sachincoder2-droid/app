package defpackage;

/* JADX INFO: renamed from: uM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8161uM1 {
    public static final C8161uM1 g = new C8161uM1(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public C8161uM1(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8161uM1)) {
            return false;
        }
        C8161uM1 c8161uM1 = (C8161uM1) obj;
        return Float.compare(this.a, c8161uM1.a) == 0 && Float.compare(this.b, c8161uM1.b) == 0 && Float.compare(this.c, c8161uM1.c) == 0 && Float.compare(this.d, c8161uM1.d) == 0 && Float.compare(this.e, c8161uM1.e) == 0 && Float.compare(this.f, c8161uM1.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "ProsodyZ(rmsDb=" + this.a + ", snrDb=" + this.b + ", spectralTilt=" + this.c + ", f0MeanHz=" + this.d + ", f0RangeHz=" + this.e + ", syllableRate=" + this.f + ")";
    }
}
