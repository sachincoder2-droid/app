package defpackage;

/* JADX INFO: renamed from: qQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7106qQ1 {
    public int a;
    public long b = 1;
    public long c = 1;
    public int d = 1;
    public float[] e = new float[0];
    public boolean f = true;
    public final float[] g = new float[64];
    public long h;
    public long i;
    public long j;

    public static long c(long j, long j2) {
        return j2 == 0 ? j : c(j2, j % j2);
    }

    public final int a(long j, float[] fArr, int i) {
        int i2 = i;
        while (true) {
            long j2 = this.i * this.c;
            long j3 = this.b;
            long j4 = j2 / j3;
            if (j4 >= j) {
                return i2;
            }
            long j5 = 16;
            if (j4 + j5 > this.h - 1) {
                return i2;
            }
            int i3 = this.d;
            long j6 = j2 % j3;
            if (i3 != j3) {
                j6 = (j6 * ((long) i3)) / j3;
            }
            int i4 = ((int) j6) * 32;
            long j7 = (j4 - j5) + 1;
            float f = 0.0f;
            for (int i5 = 0; i5 < 32; i5++) {
                if (j7 >= 0) {
                    f = (this.g[(int) (63 & j7)] * this.e[i4 + i5]) + f;
                }
                j7++;
            }
            fArr[i2] = f;
            this.i++;
            i2++;
        }
    }

    public final int b(float[] fArr) {
        if (this.f) {
            return 0;
        }
        long j = this.j;
        int iA = 0;
        for (int i = 0; i < 17; i++) {
            long j2 = this.h;
            this.g[(int) (63 & j2)] = 0.0f;
            this.h = j2 + 1;
            iA = a(j, fArr, iA);
        }
        return iA;
    }

    public final int d(float[] fArr, int i, float[] fArr2) {
        if (this.f) {
            System.arraycopy(fArr, 0, fArr2, 0, i);
            long j = i;
            this.h += j;
            this.j += j;
            this.i += j;
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < i; i2++) {
            long j2 = this.h;
            this.g[(int) (63 & j2)] = fArr[i2];
            this.h = j2 + 1;
            this.j++;
            iA = a(Long.MAX_VALUE, fArr2, iA);
        }
        return iA;
    }

    public final void e(int i) {
        double dSin;
        if (4000 > i || i >= 192001) {
            throw new IllegalArgumentException(AbstractC6494o8.j("sample rate ", i).toString());
        }
        if (i != this.a) {
            this.a = i;
            boolean z = i == 16000;
            this.f = z;
            if (!z) {
                long j = i;
                long j2 = 16000;
                long jC = c(j, j2);
                long j3 = j2 / jC;
                this.b = j3;
                this.c = j / jC;
                this.d = (int) Math.min(j3, 512L);
                double dMin = (((double) Math.min(i, 16000)) * 0.46d) / ((double) i);
                int i2 = this.d;
                this.e = new float[i2 * 32];
                for (int i3 = 0; i3 < i2; i3++) {
                    double d = ((double) i3) / ((double) this.d);
                    double d2 = 0.0d;
                    for (int i4 = 0; i4 < 32; i4++) {
                        double d3 = ((double) (i4 - 15)) - d;
                        double d4 = 2.0d * dMin;
                        double d5 = d4 * d3;
                        if (Math.abs(d5) < 1.0E-9d) {
                            dSin = 1.0d;
                        } else {
                            double d6 = d5 * 3.141592653589793d;
                            dSin = Math.sin(d6) / d6;
                        }
                        double d7 = (d3 + ((double) 16)) / 32.0d;
                        double dCos = ((d7 <= 0.0d || d7 >= 1.0d) ? 0.0d : (Math.cos(d7 * 12.566370614359172d) * 0.08d) + (0.42d - (Math.cos(6.283185307179586d * d7) * 0.5d))) * d4 * dSin;
                        this.e[(i3 * 32) + i4] = (float) dCos;
                        d2 += dCos;
                    }
                    if (d2 != 0.0d) {
                        for (int i5 = 0; i5 < 32; i5++) {
                            float[] fArr = this.e;
                            int i6 = (i3 * 32) + i5;
                            fArr[i6] = (float) (((double) fArr[i6]) / d2);
                        }
                    }
                }
            }
        }
        AbstractC0450Ei.w(this.g, 0.0f);
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
    }
}
