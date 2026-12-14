package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class F30 implements InterfaceC7011q40 {
    public final J30 a;
    public final int b = 20;
    public final C7398rW2 c = new C7398rW2(15);
    public final float[] d = new float[512];
    public final float[] e = new float[512];
    public final float[] f = new float[512];
    public final float[] g = new float[512];
    public final float[] h = new float[512];
    public final float[] i = new float[512];
    public final float[] j = new float[512];
    public final float[] k = new float[257];
    public final float[] l = new float[257];
    public final float[] m = new float[257];
    public final float[] n = new float[512];
    public final float[] o = new float[512];
    public final C1961Sw p = new C1961Sw(32768);
    public final C1961Sw q = new C1961Sw(4096);
    public final C1961Sw r;
    public int s;
    public boolean t;
    public double u;
    public double v;
    public long w;
    public long x;

    public F30(J30 j30) {
        this.a = j30;
        C1961Sw c1961Sw = new C1961Sw(4096);
        this.r = c1961Sw;
        c1961Sw.l(128);
    }

    @Override // defpackage.InterfaceC7011q40
    public final boolean a() {
        if (this.t) {
            return false;
        }
        try {
            J30 j30 = this.a;
            ByteBuffer byteBuffer = j30.i;
            byteBuffer.rewind();
            while (byteBuffer.hasRemaining()) {
                byteBuffer.put((byte) 0);
            }
            byteBuffer.rewind();
            ByteBuffer byteBuffer2 = j30.n;
            byteBuffer2.rewind();
            while (byteBuffer2.hasRemaining()) {
                byteBuffer2.put((byte) 0);
            }
            byteBuffer2.rewind();
            C1961Sw c1961Sw = this.q;
            c1961Sw.c = 0;
            c1961Sw.d = 0;
            C1961Sw c1961Sw2 = this.r;
            c1961Sw2.c = 0;
            c1961Sw2.d = 0;
            C1961Sw c1961Sw3 = this.p;
            c1961Sw3.c = 0;
            c1961Sw3.d = 0;
            c1961Sw3.l(this.s);
            AbstractC0450Ei.w(this.d, 0.0f);
            AbstractC0450Ei.w(this.e, 0.0f);
            AbstractC0450Ei.w(this.f, 0.0f);
            c1961Sw2.l(128);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // defpackage.InterfaceC7011q40
    public final void b(int i) {
        int iMax = Math.max(0, i - this.b) * 16;
        int i2 = iMax - this.s;
        C1961Sw c1961Sw = this.p;
        if (i2 > 0) {
            float[] fArr = (float[]) c1961Sw.e;
            int iMin = Math.min(i2, fArr.length - c1961Sw.d);
            for (int i3 = 0; i3 < iMin; i3++) {
                int i4 = (c1961Sw.c - 1) & c1961Sw.b;
                c1961Sw.c = i4;
                fArr[i4] = 0.0f;
                c1961Sw.d++;
            }
        } else if (i2 < 0) {
            int iMin2 = Math.min(-i2, c1961Sw.d);
            c1961Sw.c = (c1961Sw.c + iMin2) & c1961Sw.b;
            c1961Sw.d -= iMin2;
        }
        this.s = iMax;
    }

    @Override // defpackage.InterfaceC7011q40
    public final boolean c(short[] sArr, short[] sArr2) {
        C1961Sw c1961Sw;
        C1961Sw c1961Sw2;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[] fArr5;
        float[] fArr6;
        int i = 0;
        if (this.t || sArr2.length < sArr.length) {
            return false;
        }
        int length = sArr.length;
        int i2 = 0;
        while (true) {
            c1961Sw = this.q;
            if (i2 >= length) {
                break;
            }
            c1961Sw.k(sArr[i2] / 32768.0f);
            i2++;
        }
        while (true) {
            int i3 = c1961Sw.d;
            c1961Sw2 = this.r;
            if (i3 < 128) {
                break;
            }
            C1961Sw c1961Sw3 = this.p;
            if (c1961Sw3.d < 128) {
                break;
            }
            float[] fArr7 = this.o;
            float[] fArr8 = this.m;
            J30 j30 = this.a;
            float[] fArr9 = this.d;
            System.arraycopy(fArr9, 128, fArr9, i, 384);
            float[] fArr10 = this.e;
            System.arraycopy(fArr10, 128, fArr10, i, 384);
            int i4 = i;
            for (int i5 = 128; i4 < i5; i5 = 128) {
                int i6 = i4 + 384;
                fArr9[i6] = c1961Sw.j();
                fArr10[i6] = c1961Sw3.j();
                i4++;
            }
            int i7 = i;
            while (true) {
                fArr = this.j;
                fArr2 = this.i;
                fArr3 = this.h;
                fArr4 = this.g;
                if (i7 >= 512) {
                    break;
                }
                fArr4[i7] = fArr9[i7];
                fArr3[i7] = 0.0f;
                fArr2[i7] = fArr10[i7];
                fArr[i7] = 0.0f;
                i7++;
            }
            C7398rW2 c7398rW2 = this.c;
            c7398rW2.O(fArr4, fArr3, false);
            c7398rW2.O(fArr2, fArr, false);
            double d = 0.0d;
            C1961Sw c1961Sw4 = c1961Sw;
            double d2 = 0.0d;
            int i8 = 0;
            while (true) {
                fArr5 = this.k;
                fArr6 = this.l;
                if (i8 >= 257) {
                    break;
                }
                float f = fArr4[i8];
                float f2 = fArr3[i8];
                float f3 = (f2 * f2) + (f * f);
                C7398rW2 c7398rW3 = c7398rW2;
                fArr5[i8] = (float) Math.sqrt(f3);
                float f4 = fArr2[i8];
                float f5 = fArr[i8];
                float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
                fArr6[i8] = fSqrt;
                double d3 = fSqrt;
                d2 = (d3 * d3) + d2;
                i8++;
                c7398rW2 = c7398rW3;
            }
            C7398rW2 c7398rW4 = c7398rW2;
            long jNanoTime = System.nanoTime();
            try {
                j30.b(fArr5, fArr6, fArr8);
                for (int i9 = 0; i9 < 257; i9++) {
                    fArr4[i9] = fArr4[i9] * fArr8[i9];
                    fArr3[i9] = fArr3[i9] * fArr8[i9];
                }
                for (int i10 = 1; i10 < 256; i10++) {
                    int i11 = 512 - i10;
                    fArr4[i11] = fArr4[i10];
                    fArr3[i11] = -fArr3[i10];
                }
                c7398rW4.O(fArr4, fArr3, true);
                float f6 = 1.0f / 512;
                for (int i12 = 0; i12 < 512; i12++) {
                    fArr4[i12] = fArr4[i12] * f6;
                    fArr3[i12] = fArr3[i12] * f6;
                }
                float[] fArr11 = this.n;
                System.arraycopy(fArr4, 0, fArr11, 0, 512);
                j30.a(fArr11, fArr10, fArr7);
                this.w = (System.nanoTime() - jNanoTime) + this.w;
                this.x++;
                float[] fArr12 = this.f;
                System.arraycopy(fArr12, 128, fArr12, 0, 384);
                for (int i13 = 384; i13 < 512; i13++) {
                    fArr12[i13] = 0.0f;
                }
                for (int i14 = 0; i14 < 512; i14++) {
                    fArr12[i14] = fArr12[i14] + fArr7[i14];
                }
                double d4 = 0.0d;
                for (int i15 = 0; i15 < 128; i15++) {
                    c1961Sw2.k(fArr12[i15]);
                    double d5 = fArr9[i15 + 384];
                    d = (d5 * d5) + d;
                    double d6 = fArr12[i15];
                    d4 += d6 * d6;
                }
                if (d2 / 262144.0d > 3.0E-6d) {
                    this.u = (d * 0.02d) + (this.u * 0.98d);
                    this.v = (d4 * 0.02d) + (this.v * 0.98d);
                }
                c1961Sw = c1961Sw4;
                i = 0;
            } catch (Throwable unused) {
                return false;
            }
        }
        int i16 = c1961Sw2.d;
        if (i16 < sArr.length) {
            c1961Sw2.l(sArr.length - i16);
        }
        int length2 = sArr.length;
        for (int i17 = 0; i17 < length2; i17++) {
            sArr2[i17] = (short) AbstractC9316yf3.i(AbstractC7404rY0.l(c1961Sw2.j() * 32768.0f), -32768, 32767);
        }
        return true;
    }

    @Override // defpackage.InterfaceC7011q40
    public final void close() {
        if (this.t) {
            return;
        }
        this.t = true;
        try {
            J30 j30 = this.a;
            j30.getClass();
            try {
                j30.a.close();
            } catch (Throwable unused) {
            }
            j30.b.close();
        } catch (Throwable unused2) {
        }
    }

    @Override // defpackage.InterfaceC7011q40
    public final int d() {
        return 512;
    }

    @Override // defpackage.InterfaceC7011q40
    public final boolean e(float[] fArr) {
        float fLog10 = Float.NaN;
        fArr[0] = Float.NaN;
        double d = this.v;
        if (d > 1.0E-14d) {
            double d2 = this.u;
            if (d2 > 1.0E-14d) {
                fLog10 = (float) (Math.log10(d2 / d) * 10.0d);
            }
        }
        fArr[1] = fLog10;
        fArr[2] = (this.s / 16) + this.b;
        return true;
    }

    @Override // defpackage.InterfaceC7011q40
    public final float f() {
        long j = this.x;
        if (j == 0) {
            return Float.NaN;
        }
        return (float) ((this.w / j) / 1000.0d);
    }

    @Override // defpackage.InterfaceC7011q40
    public final boolean g(short[] sArr) {
        if (this.t) {
            return false;
        }
        for (short s : sArr) {
            this.p.k(s / 32768.0f);
        }
        return true;
    }
}
