package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class N90 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float[] f;

    public N90(float f, float f2, float f3, float f4, float f5, float[] fArr) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = fArr;
    }

    public final float a() {
        float[] fArr = this.f;
        float f = fArr[2] - fArr[0];
        float f2 = fArr[3] - fArr[1];
        return (float) Math.sqrt((f2 * f2) + (f * f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N90)) {
            return false;
        }
        N90 n90 = (N90) obj;
        return Float.compare(this.a, n90.a) == 0 && Float.compare(this.b, n90.b) == 0 && Float.compare(this.c, n90.c) == 0 && Float.compare(this.d, n90.d) == 0 && Float.compare(this.e, n90.e) == 0 && AbstractC2894ag3.b(this.f, n90.f);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f) + AbstractC1258Mc0.g(this.e, AbstractC1258Mc0.g(this.d, AbstractC1258Mc0.g(this.c, AbstractC1258Mc0.g(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "FaceDetection(score=" + this.a + ", x=" + this.b + ", y=" + this.c + ", w=" + this.d + ", h=" + this.e + ", landmarks=" + Arrays.toString(this.f) + ")";
    }
}
