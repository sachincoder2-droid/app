package defpackage;

/* JADX INFO: renamed from: eY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3922eY {
    public final int a;
    public final int c;
    public final double[] d;
    public final double[] e;
    public final double[] f;
    public double g;
    public double h;
    public double i;
    public long k;
    public int l;
    public int m;
    public final double[] n;
    public boolean o;
    public float p;
    public int q;
    public float s;
    public final int b = 300;
    public double j = 1.0d;
    public float r = Float.NaN;

    public C3922eY(int i, int i2) {
        this.a = i;
        int i3 = (i2 - i) + 1;
        this.c = i3;
        this.d = new double[i3];
        this.e = new double[i3];
        this.f = new double[i3];
        this.n = new double[i3];
    }

    public final void a(float f, float[] fArr, int i, long j) {
        double[] dArr;
        double[] dArr2;
        double[] dArr3;
        int i2;
        double[] dArr4;
        double dG;
        double d;
        double d2 = this.j * 1.0003333333333333d;
        this.j = d2;
        double d3 = f;
        double d4 = d2 * d3;
        this.g += d2;
        this.h += d4;
        this.i = (d4 * d3) + this.i;
        int i3 = this.a;
        long j2 = j - ((long) i3);
        int i4 = 0;
        while (true) {
            dArr = this.d;
            dArr2 = this.f;
            dArr3 = this.e;
            i2 = this.c;
            if (i4 >= i2) {
                break;
            }
            double d5 = fArr[(int) (((long) i) & j2)];
            double d6 = d3;
            double d7 = this.j * d5;
            dArr3[i4] = dArr3[i4] + d7;
            dArr2[i4] = (d5 * d7) + dArr2[i4];
            dArr[i4] = (d7 * d6) + dArr[i4];
            j2--;
            i4++;
            d3 = d6;
        }
        double d8 = this.j;
        if (d8 > 1000000.0d) {
            double d9 = 1.0d / d8;
            for (int i5 = 0; i5 < i2; i5++) {
                dArr[i5] = dArr[i5] * d9;
                dArr3[i5] = dArr3[i5] * d9;
                dArr2[i5] = dArr2[i5] * d9;
            }
            this.g *= d9;
            this.h *= d9;
            this.i *= d9;
            this.j = 1.0d;
        }
        this.k++;
        int i6 = this.l + 1;
        this.l = i6;
        if (i6 >= 100) {
            this.l = 0;
            double d10 = this.g * this.i;
            double d11 = this.h;
            double d12 = d10 - (d11 * d11);
            double d13 = 1.0E-9d;
            if (d12 <= 1.0E-9d) {
                return;
            }
            int i7 = -1;
            int i8 = 0;
            double d14 = -2.0d;
            while (true) {
                dArr4 = this.n;
                dG = 0.0d;
                if (i8 >= i2) {
                    break;
                }
                double d15 = d12;
                double d16 = this.g;
                double d17 = dArr2[i8] * d16;
                double d18 = dArr3[i8];
                double d19 = d17 - (d18 * d18);
                dG = d19 > d13 ? ((d16 * dArr[i8]) - (d18 * this.h)) / Math.sqrt(d19 * d15) : 0.0d;
                dArr4[i8] = dG;
                if (dG > d14) {
                    i7 = i8;
                    d14 = dG;
                }
                i8++;
                d12 = d15;
                d13 = 1.0E-9d;
            }
            if (i7 < 0) {
                return;
            }
            double d20 = -2.0d;
            for (int i9 = 0; i9 < i2; i9++) {
                if (Math.abs(i9 - i7) >= 15) {
                    double d21 = dArr4[i9];
                    if (d21 > d20) {
                        d20 = d21;
                    }
                }
            }
            if (1 > i7 || i7 >= i2 - 1) {
                d = d20;
            } else {
                double d22 = dArr4[i7 - 1];
                double d23 = dArr4[i7];
                double d24 = dArr4[i7 + 1];
                d = d20;
                double d25 = (d22 - (((double) 2) * d23)) + d24;
                if (d25 < 0.0d) {
                    dG = AbstractC9316yf3.g(((d22 - d24) * 0.5d) / d25, -0.5d, 0.5d);
                }
            }
            float f2 = (float) (((double) (i3 + i7)) + dG);
            boolean z = 1 <= i7 && i7 < i2 - 1 && d14 >= 0.3d && d14 - d >= 0.04d;
            this.r = z ? f2 : Float.NaN;
            this.s = (float) d14;
            if (z) {
                if (!this.o) {
                    if (this.k < this.b) {
                        return;
                    }
                    this.o = true;
                    this.p = f2;
                    this.m = 0;
                    this.q++;
                    return;
                }
                float f3 = f2 - this.p;
                if (Math.abs(f3) <= 8.0f) {
                    this.m = 0;
                    this.p = AbstractC9316yf3.h(f3, -0.5f, 0.5f) + this.p;
                    return;
                }
                int i10 = this.m + 1;
                this.m = i10;
                if (i10 >= 5) {
                    this.m = 0;
                    this.p = f2;
                    this.q++;
                }
            }
        }
    }

    public final void b() {
        AbstractC0450Ei.v(this.d, 0.0d);
        AbstractC0450Ei.v(this.e, 0.0d);
        AbstractC0450Ei.v(this.f, 0.0d);
        this.g = 0.0d;
        this.h = 0.0d;
        this.i = 0.0d;
        this.j = 1.0d;
        this.k = 0L;
        this.l = 0;
        this.m = 0;
        this.o = false;
        this.p = 0.0f;
        this.q = 0;
        this.r = Float.NaN;
        this.s = 0.0f;
    }
}
