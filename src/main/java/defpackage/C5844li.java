package defpackage;

import java.util.Arrays;

/* JADX INFO: renamed from: li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5844li {
    public static float[] s;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public float h;
    public float i;
    public final float[] j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final boolean q;
    public final boolean r;

    public C5844li(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        float f7 = f3;
        this.a = f;
        this.b = f2;
        this.c = f7;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        float f8 = f5 - f7;
        float f9 = f6 - f4;
        int i2 = 1;
        boolean z2 = i == 1 || (i == 4 ? f9 > 0.0f : !(i != 5 || f9 >= 0.0f));
        this.q = z2;
        float f10 = f2 - f;
        float f11 = 1 / f10;
        this.k = f11;
        boolean z3 = 3 == i;
        if (z3 || Math.abs(f8) < 0.001f || Math.abs(f9) < 0.001f) {
            float fHypot = (float) Math.hypot(f9, f8);
            this.g = fHypot;
            this.p = fHypot * f11;
            this.n = f8 / f10;
            this.o = f9 / f10;
            this.j = new float[101];
            this.l = Float.NaN;
            this.m = Float.NaN;
            z = true;
        } else {
            this.j = new float[101];
            this.l = (z2 ? -1 : 1) * f8;
            this.m = f9 * (z2 ? 1 : -1);
            this.n = z2 ? f5 : f7;
            this.o = z2 ? f4 : f6;
            float f12 = f4 - f6;
            int length = C1799Rh1.b().length;
            float fHypot2 = 0.0f;
            float f13 = 0.0f;
            float f14 = 0.0f;
            int i3 = 0;
            while (i3 < length) {
                double radians = (float) Math.toRadians((((double) i3) * 90.0d) / ((double) (C1799Rh1.b().length - i2)));
                float fSin = ((float) Math.sin(radians)) * f8;
                float fCos = ((float) Math.cos(radians)) * f12;
                if (i3 > 0) {
                    fHypot2 += (float) Math.hypot(fSin - f13, fCos - f14);
                    C1799Rh1.b()[i3] = fHypot2;
                }
                i3++;
                f12 = f12;
                f14 = fCos;
                f13 = fSin;
                i2 = 1;
            }
            this.g = fHypot2;
            int length2 = C1799Rh1.b().length;
            for (int i4 = 0; i4 < length2; i4++) {
                float[] fArrB = C1799Rh1.b();
                fArrB[i4] = fArrB[i4] / fHypot2;
            }
            float[] fArr = this.j;
            int length3 = fArr.length;
            for (int i5 = 0; i5 < length3; i5++) {
                float length4 = i5 / (fArr.length - 1);
                float[] fArrB2 = C1799Rh1.b();
                int iBinarySearch = Arrays.binarySearch(fArrB2, 0, fArrB2.length, length4);
                if (iBinarySearch >= 0) {
                    fArr[i5] = iBinarySearch / (C1799Rh1.b().length - 1);
                } else if (iBinarySearch == -1) {
                    fArr[i5] = 0.0f;
                } else {
                    int i6 = -iBinarySearch;
                    int i7 = i6 - 2;
                    fArr[i5] = (((length4 - C1799Rh1.b()[i7]) / (C1799Rh1.b()[i6 - 1] - C1799Rh1.b()[i7])) + i7) / (C1799Rh1.b().length - 1);
                }
            }
            this.p = this.g * this.k;
            z = z3;
        }
        this.r = z;
    }

    public final float a() {
        float f = this.l * this.i;
        float fHypot = this.p / ((float) Math.hypot(f, (-this.m) * this.h));
        if (this.q) {
            f = -f;
        }
        return f * fHypot;
    }

    public final float b() {
        float f = this.l * this.i;
        float f2 = (-this.m) * this.h;
        float fHypot = this.p / ((float) Math.hypot(f, f2));
        return this.q ? (-f2) * fHypot : f2 * fHypot;
    }

    public final void c(float f) {
        float f2 = (this.q ? this.b - f : f - this.a) * this.k;
        float fC = 0.0f;
        if (f2 > 0.0f) {
            fC = 1.0f;
            if (f2 < 1.0f) {
                float[] fArr = this.j;
                float length = f2 * (fArr.length - 1);
                int i = (int) length;
                float f3 = fArr[i];
                fC = AbstractC6494o8.c(fArr[i + 1], f3, length - i, f3);
            }
        }
        double d = fC * 1.5707964f;
        this.h = (float) Math.sin(d);
        this.i = (float) Math.cos(d);
    }
}
