package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class J92 extends AbstractC0296Cv1 {
    public final float[] e;
    public final int[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public final float[][] l;
    public final int[] m;
    public final float[][] n;
    public final int[] o;
    public final float[] p;
    public float q;
    public RadialGradient r;
    public int s;
    public float t;
    public float u;

    public J92() {
        int[] iArr;
        super(EnumC0400Dv1.SHARD);
        this.e = new float[288];
        this.f = new int[384];
        this.g = new float[384];
        this.h = new float[96];
        this.i = new float[96];
        this.j = new float[96];
        this.k = new float[96];
        float[][] fArr = new float[4][];
        for (int i = 0; i < 4; i++) {
            fArr[i] = new float[1536];
        }
        this.l = fArr;
        this.m = new int[4];
        float[][] fArr2 = new float[3][];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr2[i2] = new float[192];
        }
        this.n = fArr2;
        this.o = new int[3];
        this.p = new float[3];
        this.s = -1;
        this.t = Float.NaN;
        this.u = Float.NaN;
        Q93.b(this.e, 96);
        float[] fArr3 = new float[4];
        for (int i3 = 0; i3 < 96; i3++) {
            Arrays.fill(fArr3, 0, 4, Float.MAX_VALUE);
            int i4 = 0;
            while (true) {
                iArr = this.f;
                if (i4 >= 4) {
                    break;
                }
                iArr[(i3 * 4) + i4] = -1;
                i4++;
            }
            for (int i5 = 0; i5 < 96; i5++) {
                if (i3 != i5) {
                    int i6 = i3 * 3;
                    float[] fArr4 = this.e;
                    int i7 = i5 * 3;
                    float f = fArr4[i6] - fArr4[i7];
                    float f2 = fArr4[i6 + 1] - fArr4[i7 + 1];
                    float f3 = fArr4[i6 + 2] - fArr4[i7 + 2];
                    float f4 = (f3 * f3) + (f2 * f2) + (f * f);
                    for (int i8 = 0; i8 < 4; i8++) {
                        if (f4 < fArr3[i8]) {
                            int i9 = i8 + 1;
                            if (i9 <= 3) {
                                int i10 = 3;
                                while (true) {
                                    fArr3[i10] = fArr3[i10 - 1];
                                    int i11 = (i3 * 4) + i10;
                                    iArr[i11] = iArr[i11 - 1];
                                    if (i10 == i9) {
                                        break;
                                    } else {
                                        i10--;
                                    }
                                }
                            }
                            fArr3[i8] = f4;
                            iArr[(i3 * 4) + i8] = i5;
                            break;
                        }
                    }
                }
            }
            for (int i12 = 0; i12 < 4; i12++) {
                this.g[(i3 * 4) + i12] = (float) Math.sqrt(fArr3[i12]);
            }
        }
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        float[][] fArr5;
        float[][] fArr6;
        int i;
        float f;
        char c;
        int i2;
        float f2;
        C9382yv1 c9382yv2 = c9382yv1;
        float f3 = c9382yv2.f;
        float fA = a(c9382yv2, c9382yv1.d() ? 1.6f : c9382yv1.e() ? 1.3f : 1.0f);
        float f4 = fA * 6.2831855f;
        double d = f4;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float f5 = f3;
        double dSin = ((float) Math.sin(0.37f * f4)) * 0.6f;
        float fSin2 = (float) Math.sin(dSin);
        float fCos2 = (float) Math.cos(dSin);
        float fCos3 = (float) Math.cos(f4 * 0.6f);
        float fSin3 = (float) Math.sin(0.43f * f4);
        float fSin4 = (float) Math.sin(0.77f * f4);
        int i3 = 0;
        while (true) {
            fArr = this.k;
            fArr2 = this.j;
            fArr3 = this.i;
            fArr4 = this.h;
            if (i3 >= 96) {
                break;
            }
            int i4 = i3 * 3;
            float fC = Q93.c(i3, 5) * 6.2831855f;
            float f6 = fSin2;
            float f7 = fCos2;
            float fSin5 = (0.22f * f5 * ((float) Math.sin((fC * 0.7f) + (2.3f * f4)))) + (((float) Math.sin((2.1f * fC) + (1.7f * f4))) * 0.033f) + (((float) Math.sin((0.9f * f4) + fC)) * 0.055f) + 1.0f;
            float[] fArr7 = this.e;
            float f8 = fArr7[i4] * fSin5;
            float f9 = fArr7[i4 + 1] * fSin5;
            float f10 = fArr7[i4 + 2] * fSin5;
            float f11 = f8 - fCos3;
            float f12 = f9 - fSin3;
            float f13 = f10 - fSin4;
            fArr[i3] = ((float) Math.sqrt((f13 * f13) + (f12 * f12) + (f11 * f11))) * 0.5f;
            float fD = Q93.d(f8, f9, f10, fSin, fCos, f6, f7, this.p);
            float f14 = c9382yv1.a;
            float[] fArr8 = this.p;
            float f15 = fArr8[0];
            float f16 = this.q;
            fArr4[i3] = (f15 * f16) + f14;
            fArr3[i3] = (fArr8[1] * f16) + c9382yv1.b;
            fArr2[i3] = fD;
            i3++;
            c9382yv2 = c9382yv1;
            fSin2 = f6;
            fCos2 = f7;
        }
        C9382yv1 c9382yv3 = c9382yv2;
        int i5 = AbstractC9316yf3.i((int) (f5 * 6.0f), 0, 6);
        float f17 = 0.0f;
        int i6 = -14774017;
        if (i5 != this.s || c9382yv3.a != this.t || c9382yv3.b != this.u) {
            this.s = i5;
            this.t = c9382yv3.a;
            this.u = c9382yv3.b;
            this.r = new RadialGradient(c9382yv3.a, c9382yv3.b, (((i5 / 6.0f) * 0.3f) + 0.9f) * this.q, new int[]{T93.e(c9382yv3.g(-16041332), 165), T93.e(c9382yv3.g(-14774017), 70), 0}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
        }
        int i7 = 96;
        Paint paint = c9650zv1.a;
        paint.setShader(this.r);
        canvas.drawCircle(c9382yv3.a, c9382yv3.b, this.q * 1.2f, paint);
        paint.setShader(null);
        int[] iArr = this.m;
        AbstractC0450Ei.s(0, iArr);
        float f18 = (0.42f * f5) + 0.34f + (c9382yv1.d() ? 0.12f : 0.0f);
        int i8 = 0;
        while (true) {
            fArr5 = this.l;
            if (i8 >= i7) {
                break;
            }
            int i9 = 0;
            int i10 = 4;
            while (i9 < i10) {
                int i11 = (i8 * 4) + i9;
                int i12 = this.f[i11];
                if (i12 >= 0) {
                    if (i12 < i8) {
                        i2 = 1;
                    } else {
                        float fC2 = Q93.c(i11, 61) + (((Q93.c(i11, 23) * 1.4f) + 0.6f) * fA);
                        float f19 = fC2 - ((int) fC2);
                        if (f19 < f17) {
                            f2 = 1.0f;
                            f19 += 1.0f;
                        } else {
                            f2 = 1.0f;
                        }
                        if (f19 <= f18) {
                            int i13 = AbstractC9316yf3.i((int) ((((fArr2[i8] + fArr2[i12]) * 0.5f) + f2) * 0.5f * 4), 0, 3);
                            float[] fArr9 = fArr5[i13];
                            int i14 = iArr[i13];
                            int i15 = i14 + 4;
                            if (i15 <= fArr9.length) {
                                fArr9[i14] = fArr4[i8];
                                fArr9[i14 + 1] = fArr3[i8];
                                fArr9[i14 + 2] = fArr4[i12];
                                fArr9[i14 + 3] = fArr3[i12];
                                iArr[i13] = i15;
                            }
                        }
                    }
                    i9 += i2;
                    i10 = 4;
                    f17 = 0.0f;
                }
                i2 = 1;
                i9 += i2;
                i10 = 4;
                f17 = 0.0f;
            }
            i8++;
            i6 = -14774017;
            f17 = 0.0f;
            i7 = 96;
        }
        int iG = c9382yv3.g(i6);
        int iF = c9382yv3.f(-10499841);
        Paint paint2 = c9650zv1.c;
        paint2.setShader(null);
        int i16 = 0;
        while (i16 < 4) {
            int i17 = iArr[i16];
            if (i17 != 0) {
                float f20 = i16 / 3.0f;
                paint2.setColor(T93.e(i16 == 3 ? iF : iG, (int) (c9382yv1.c() * ((190 * f20 * f20) + 22))));
                paint2.setStrokeWidth(AbstractC9316yf3.b(((f20 * 0.01f) + 0.005f) * c9382yv3.c, 1.0f));
                canvas.drawLines(fArr5[i16], 0, i17, paint2);
            }
            i16++;
        }
        int[] iArr2 = this.o;
        AbstractC0450Ei.s(0, iArr2);
        Paint paint3 = c9650zv1.e;
        paint3.setShader(null);
        float f21 = (c9382yv1.d() ? 2.2f : c9382yv1.e() ? 1.6f : 1.0f) * fA * 1.6f;
        float f22 = f21 - ((int) f21);
        if (f22 < 0.0f) {
            f22 += 1.0f;
        }
        float f23 = f22 * 2.2f;
        int iA = c9382yv3.a(-2690817);
        int i18 = 0;
        while (true) {
            fArr6 = this.n;
            if (i18 >= 96) {
                break;
            }
            float f24 = fArr2[i18];
            float fH = 1.0f - AbstractC9316yf3.h(Math.abs(f23 - fArr[i18]) / 0.3f, 0.0f, 1.0f);
            if (fH > 0.05f) {
                f = f5;
                i = i18;
                c9650zv1.b(canvas, fArr4[i18], fArr3[i18], AbstractC6494o8.r(f, 0.008f, (fH * 0.02f) + 0.01f, c9382yv3.c), iA, (((f24 + 1.0f) * 0.5f * 0.65f) + 0.35f) * c9382yv1.c());
                c = 0;
            } else {
                i = i18;
                f = f5;
                c = 0;
                int i19 = AbstractC9316yf3.i((int) ((f24 + 1.0f) * 0.5f * 3.0f), 0, 2);
                float[] fArr10 = fArr6[i19];
                int i20 = iArr2[i19];
                fArr10[i20] = fArr4[i];
                fArr10[i20 + 1] = fArr3[i];
                iArr2[i19] = i20 + 2;
            }
            i18 = i + 1;
            f5 = f;
        }
        int iF2 = c9382yv3.f(-10499841);
        for (int i21 = 0; i21 < 3; i21++) {
            int i22 = iArr2[i21];
            if (i22 != 0) {
                float f25 = i21 / 2.0f;
                paint3.setColor(T93.e(iF2, (int) (c9382yv1.c() * ((150 * f25) + 55))));
                paint3.setStrokeWidth(((f25 * 0.011f) + 0.009f) * c9382yv3.c);
                canvas.drawPoints(fArr6[i21], 0, i22, paint3);
            }
        }
        L93.c(canvas, c9382yv3, c9650zv1, (c9382yv3.c * 0.94f) + c9382yv3.b);
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void d(float f) {
        this.q = f * 0.66f;
        this.s = -1;
    }
}
