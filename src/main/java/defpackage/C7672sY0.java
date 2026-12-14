package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: sY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7672sY0 {
    public final float[] a;

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(long j, float[] fArr) {
        float fE = C1935Sp1.e(j);
        float f = C1935Sp1.f(j);
        float f2 = 1 / (((fArr[7] * f) + (fArr[3] * fE)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return R73.a(((fArr[4] * f) + (fArr[0] * fE) + fArr[12]) * f2, ((fArr[5] * f) + (fArr[1] * fE) + fArr[13]) * f2);
    }

    public static final void c(float[] fArr, C3981ek1 c3981ek1) {
        long jB = b(R73.a(c3981ek1.b, c3981ek1.c), fArr);
        long jB2 = b(R73.a(c3981ek1.b, c3981ek1.e), fArr);
        long jB3 = b(R73.a(c3981ek1.d, c3981ek1.c), fArr);
        long jB4 = b(R73.a(c3981ek1.d, c3981ek1.e), fArr);
        c3981ek1.b = Math.min(Math.min(C1935Sp1.e(jB), C1935Sp1.e(jB2)), Math.min(C1935Sp1.e(jB3), C1935Sp1.e(jB4)));
        c3981ek1.c = Math.min(Math.min(C1935Sp1.f(jB), C1935Sp1.f(jB2)), Math.min(C1935Sp1.f(jB3), C1935Sp1.f(jB4)));
        c3981ek1.d = Math.max(Math.max(C1935Sp1.e(jB), C1935Sp1.e(jB2)), Math.max(C1935Sp1.e(jB3), C1935Sp1.e(jB4)));
        c3981ek1.e = Math.max(Math.max(C1935Sp1.f(jB), C1935Sp1.f(jB2)), Math.max(C1935Sp1.f(jB3), C1935Sp1.f(jB4)));
    }

    public static final void d(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                fArr[(i2 * 4) + i] = i == i2 ? 1.0f : 0.0f;
                i2++;
            }
            i++;
        }
    }

    public static final void e(float[] fArr, float f) {
        double d = (((double) f) * 3.141592653589793d) / 180.0d;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        float f2 = fArr[0];
        float f3 = fArr[4];
        float f4 = (fSin * f3) + (fCos * f2);
        float f5 = -fSin;
        float f6 = (f3 * fCos) + (f2 * f5);
        float f7 = fArr[1];
        float f8 = fArr[5];
        float f9 = (fSin * f8) + (fCos * f7);
        float f10 = (f8 * fCos) + (f7 * f5);
        float f11 = fArr[2];
        float f12 = fArr[6];
        float f13 = (fSin * f12) + (fCos * f11);
        float f14 = (f12 * fCos) + (f11 * f5);
        float f15 = fArr[3];
        float f16 = fArr[7];
        float f17 = (fSin * f16) + (fCos * f15);
        fArr[0] = f4;
        fArr[1] = f9;
        fArr[2] = f13;
        fArr[3] = f17;
        fArr[4] = f6;
        fArr[5] = f10;
        fArr[6] = f14;
        fArr[7] = (fCos * f16) + (f5 * f15);
    }

    public static final void f(float f, float f2, float f3, float[] fArr) {
        fArr[0] = fArr[0] * f;
        fArr[1] = fArr[1] * f;
        fArr[2] = fArr[2] * f;
        fArr[3] = fArr[3] * f;
        fArr[4] = fArr[4] * f2;
        fArr[5] = fArr[5] * f2;
        fArr[6] = fArr[6] * f2;
        fArr[7] = fArr[7] * f2;
        fArr[8] = fArr[8] * f3;
        fArr[9] = fArr[9] * f3;
        fArr[10] = fArr[10] * f3;
        fArr[11] = fArr[11] * f3;
    }

    public static final void g(float[] fArr, float[] fArr2) {
        float fA = AbstractC6327nW2.a(fArr, 0, fArr2, 0);
        float fA2 = AbstractC6327nW2.a(fArr, 0, fArr2, 1);
        float fA3 = AbstractC6327nW2.a(fArr, 0, fArr2, 2);
        float fA4 = AbstractC6327nW2.a(fArr, 0, fArr2, 3);
        float fA5 = AbstractC6327nW2.a(fArr, 1, fArr2, 0);
        float fA6 = AbstractC6327nW2.a(fArr, 1, fArr2, 1);
        float fA7 = AbstractC6327nW2.a(fArr, 1, fArr2, 2);
        float fA8 = AbstractC6327nW2.a(fArr, 1, fArr2, 3);
        float fA9 = AbstractC6327nW2.a(fArr, 2, fArr2, 0);
        float fA10 = AbstractC6327nW2.a(fArr, 2, fArr2, 1);
        float fA11 = AbstractC6327nW2.a(fArr, 2, fArr2, 2);
        float fA12 = AbstractC6327nW2.a(fArr, 2, fArr2, 3);
        float fA13 = AbstractC6327nW2.a(fArr, 3, fArr2, 0);
        float fA14 = AbstractC6327nW2.a(fArr, 3, fArr2, 1);
        float fA15 = AbstractC6327nW2.a(fArr, 3, fArr2, 2);
        float fA16 = AbstractC6327nW2.a(fArr, 3, fArr2, 3);
        fArr[0] = fA;
        fArr[1] = fA2;
        fArr[2] = fA3;
        fArr[3] = fA4;
        fArr[4] = fA5;
        fArr[5] = fA6;
        fArr[6] = fA7;
        fArr[7] = fA8;
        fArr[8] = fA9;
        fArr[9] = fA10;
        fArr[10] = fA11;
        fArr[11] = fA12;
        fArr[12] = fA13;
        fArr[13] = fA14;
        fArr[14] = fA15;
        fArr[15] = fA16;
    }

    public static final void h(float f, float f2, float f3, float[] fArr) {
        float f4 = (fArr[8] * f3) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f5 = (fArr[9] * f3) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f6 = (fArr[10] * f3) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14];
        float f7 = (fArr[11] * f3) + (fArr[7] * f2) + (fArr[3] * f) + fArr[15];
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        fArr[15] = f7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7672sY0) {
            return AbstractC2894ag3.b(this.a, ((C7672sY0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.a;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return AbstractC6136mn2.g(sb.toString());
    }
}
