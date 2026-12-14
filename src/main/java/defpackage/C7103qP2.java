package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: qP2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7103qP2 {
    public final C6835pP2 a;
    public final double[] b;
    public final double[] c;
    public final double d;
    public final int e;
    public final double f;
    public final double[] g;
    public int h;
    public double i;
    public final double[] j;
    public double k;
    public int l;
    public final double[] m;
    public int n;
    public int o;

    public C7103qP2(C6835pP2 c6835pP2, int i) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        C6835pP2 c6835pP3 = (i & 1) != 0 ? C6835pP2.f : c6835pP2;
        this.a = c6835pP3;
        List list = c6835pP3.a;
        this.b = new double[list.size() * 5];
        this.c = new double[list.size() * 2];
        double d7 = 10.0d;
        this.d = Math.pow(10.0d, c6835pP3.b / 20.0d);
        double d8 = 24000;
        int iK = AbstractC7404rY0.k((c6835pP3.d * d8) / 1000.0d);
        iK = iK < 1 ? 1 : iK;
        this.e = iK;
        this.f = Math.exp((-1.0d) / ((c6835pP3.e * 0.001d) * d8));
        this.g = new double[iK];
        this.i = 1.0d;
        this.j = new double[iK];
        this.m = new double[iK - 1];
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C6567oP2 c6567oP2 = (C6567oP2) obj;
            int i4 = i2 * 5;
            double dPow = Math.pow(d7, c6567oP2.c / 40.0d);
            double d9 = (c6567oP2.b * 6.283185307179586d) / d8;
            double dSin = Math.sin(d9) / (c6567oP2.d * 2.0d);
            double dCos = Math.cos(d9);
            int iC = AbstractC0094Ax.C(c6567oP2.a);
            if (iC == 0) {
                double d10 = dSin * dPow;
                d = d10 + 1.0d;
                d2 = dCos * (-2.0d);
                d3 = 1.0d - d10;
                double d11 = dSin / dPow;
                d4 = d11 + 1.0d;
                d5 = 1.0d - d11;
                d6 = d2;
            } else {
                if (iC != 1) {
                    throw new C6288nN();
                }
                double dSqrt = Math.sqrt(dPow) * 2.0d * dSin;
                double d12 = dPow + 1.0d;
                double d13 = dPow - 1.0d;
                double d14 = d13 * dCos;
                double d15 = d12 + d14;
                d = (d15 + dSqrt) * dPow;
                double d16 = dCos * d12;
                d2 = (d13 + d16) * (-2.0d) * dPow;
                d3 = (d15 - dSqrt) * dPow;
                double d17 = d12 - d14;
                d4 = d17 + dSqrt;
                d6 = (d13 - d16) * 2.0d;
                d5 = d17 - dSqrt;
            }
            double[] dArr = this.b;
            dArr[i4] = d / d4;
            dArr[i4 + 1] = d2 / d4;
            dArr[i4 + 2] = d3 / d4;
            dArr[i4 + 3] = d6 / d4;
            dArr[i4 + 4] = d5 / d4;
            i2 = i3;
            d7 = 10.0d;
        }
        d();
    }

    public static int c(byte[] bArr, int i, double d) {
        int i2 = AbstractC9316yf3.i((int) Math.floor((d * 32768.0d) + 0.5d), -32768, 32767);
        bArr[i] = (byte) i2;
        bArr[i + 1] = (byte) (i2 >> 8);
        return i + 2;
    }

    public final byte[] a() {
        int i = this.e - 1;
        byte[] bArr = new byte[(i - this.o) * 2];
        int iC = 0;
        for (int i2 = 0; i2 < i; i2++) {
            double dE = e(0.0d);
            int i3 = this.o;
            if (i3 > 0) {
                this.o = i3 - 1;
            } else {
                iC = c(bArr, iC, dE);
            }
        }
        this.o = i;
        return bArr;
    }

    public final byte[] b(int i, byte[] bArr) {
        int i2 = i / 2;
        int i3 = i2 * 2;
        byte[] bArr2 = new byte[i3];
        int iC = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i4 * 2;
            double dE = e(((double) ((bArr[i5 + 1] << 8) | (bArr[i5] & 255))) / 32768.0d);
            int i6 = this.o;
            if (i6 > 0) {
                this.o = i6 - 1;
            } else {
                iC = c(bArr2, iC, dE);
            }
        }
        return iC == i3 ? bArr2 : Arrays.copyOf(bArr2, iC);
    }

    public final void d() {
        AbstractC0450Ei.v(this.c, 0.0d);
        AbstractC0450Ei.v(this.g, 1.0d);
        this.h = 0;
        this.i = 1.0d;
        AbstractC0450Ei.v(this.j, 1.0d);
        int i = this.e;
        this.k = i;
        this.l = 0;
        AbstractC0450Ei.v(this.m, 0.0d);
        this.n = 0;
        this.o = i - 1;
    }

    public final double e(double d) {
        double d2;
        int i = 0;
        int i2 = 0;
        while (true) {
            double[] dArr = this.b;
            if (i >= dArr.length) {
                break;
            }
            double d3 = dArr[i] * d;
            double[] dArr2 = this.c;
            double d4 = d3 + dArr2[i2];
            int i3 = i2 + 1;
            dArr2[i2] = ((dArr[i + 1] * d) - (dArr[i + 3] * d4)) + dArr2[i3];
            dArr2[i3] = (dArr[i + 2] * d) - (dArr[i + 4] * d4);
            i += 5;
            i2 += 2;
            d = d4;
        }
        double d5 = d * this.d;
        double dAbs = Math.abs(d5);
        double d6 = this.a.c;
        double d7 = dAbs <= d6 ? 1.0d : d6 / dAbs;
        int i4 = this.l;
        double[] dArr3 = this.g;
        if (dArr3[i4] < 1.0d) {
            this.h--;
        }
        if (d7 < 1.0d) {
            this.h++;
        }
        dArr3[i4] = d7;
        if (this.h > 0) {
            d2 = 1.0d;
            for (double d8 : dArr3) {
                if (d8 < d2) {
                    d2 = d8;
                }
            }
        } else {
            d2 = 1.0d;
        }
        double dMin = Math.min(d2, 1.0d - ((1.0d - this.i) * this.f));
        this.i = dMin;
        double d9 = this.k;
        int i5 = this.l;
        double[] dArr4 = this.j;
        double d10 = (dMin - dArr4[i5]) + d9;
        this.k = d10;
        dArr4[i5] = dMin;
        int i6 = i5 + 1;
        int i7 = this.e;
        this.l = i6 == i7 ? 0 : i5 + 1;
        double[] dArr5 = this.m;
        if (dArr5.length != 0) {
            int i8 = this.n;
            double d11 = dArr5[i8];
            dArr5[i8] = d5;
            this.n = i8 + 1 != dArr5.length ? i8 + 1 : 0;
            d5 = d11;
        }
        return (d10 / ((double) i7)) * d5;
    }
}
