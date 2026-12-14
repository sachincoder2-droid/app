package defpackage;

/* JADX INFO: renamed from: Lq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1211Lq0 {
    public final float a = -0.2f;
    public final float b = 0.55f;
    public final float c = 0.4f;
    public final float d = 0.35f;
    public final float e = 0.3f;
    public final float f = 3.0f;
    public final float g = 0.6f;
    public final float h = 0.8f;
    public final float i = 0.8f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211Lq0)) {
            return false;
        }
        C1211Lq0 c1211Lq0 = (C1211Lq0) obj;
        return Float.compare(this.a, c1211Lq0.a) == 0 && Float.compare(this.b, c1211Lq0.b) == 0 && Float.compare(this.c, c1211Lq0.c) == 0 && Float.compare(this.d, c1211Lq0.d) == 0 && Float.compare(this.e, c1211Lq0.e) == 0 && Float.compare(this.f, c1211Lq0.f) == 0 && Float.compare(this.g, c1211Lq0.g) == 0 && Float.compare(this.h, c1211Lq0.h) == 0 && Float.compare(this.i, c1211Lq0.i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.i) + AbstractC1258Mc0.g(this.h, AbstractC1258Mc0.g(this.g, AbstractC1258Mc0.g(this.f, AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "Weights(bias=" + this.a + ", rms=" + this.b + ", rate=" + this.c + ", f0Range=" + this.d + ", tilt=" + this.e + ", name=" + this.f + ", question=" + this.g + ", owner=" + this.h + ", length=" + this.i + ")";
    }
}
