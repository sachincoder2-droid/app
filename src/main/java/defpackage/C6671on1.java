package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: on1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6671on1 extends AbstractC0296Cv1 {
    public static final float[] s = {0.88f, 0.78f, 0.94f, 0.7f};
    public static final float[] t = {12.0f, -28.0f, 58.0f, -66.0f};
    public static final float[] u = {0.4f, 1.9f, 3.1f, 2.4f};
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[][] i;
    public final int[] j;
    public final float[][] k;
    public final int[] l;
    public final float[] m;
    public float n;
    public RadialGradient o;
    public int p;
    public float q;
    public float r;

    public C6671on1() {
        char c;
        super(EnumC0400Dv1.NEURAL_CORE);
        this.e = new float[2244];
        this.f = new float[748];
        this.g = new float[748];
        this.h = new float[748];
        float[][] fArr = new float[4][];
        for (int i = 0; i < 4; i++) {
            fArr[i] = new float[2992];
        }
        this.i = fArr;
        this.j = new int[4];
        float[][] fArr2 = new float[3][];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr2[i2] = new float[108];
        }
        this.k = fArr2;
        this.l = new int[3];
        this.m = new float[3];
        this.p = -1;
        this.q = Float.NaN;
        this.r = Float.NaN;
        for (int i3 = 0; i3 < 22; i3++) {
            float fC = (Q93.c(i3, 71) - 0.5f) * 2.4f;
            float fC2 = Q93.c(i3, 137) * 6.2831855f;
            float fRound = Math.round(fC / 0.1963495f) * 0.1963495f;
            float fRound2 = Math.round(fC2 / 0.1963495f) * 0.1963495f;
            boolean z = Q93.c(i3, 211) > 0.5f;
            int i4 = 0;
            while (i4 < 34) {
                int i5 = ((i3 * 34) + i4) * 3;
                double d = fRound;
                double d2 = fRound2;
                float fH = fRound;
                float fCos = ((float) Math.cos(d)) * ((float) Math.cos(d2));
                float[] fArr3 = this.e;
                fArr3[i5] = fCos;
                float f = fRound2;
                fArr3[i5 + 1] = (float) Math.sin(d);
                fArr3[i5 + 2] = ((float) Math.cos(d)) * ((float) Math.sin(d2));
                z = i4 % 4 == 3 ? !z : z;
                if (z) {
                    fRound2 = f + 0.1963495f;
                    c = 0;
                } else {
                    int i6 = (((i3 * 31) + i4) * 374761393) - 1524392417;
                    int i7 = (i6 ^ (i6 >>> 13)) * 1274126177;
                    c = 0;
                    fH = AbstractC9316yf3.h(((((float) ((i7 ^ (i7 >>> 16)) & Reader.READ_DONE)) / 2.1474836E9f > 0.5f ? 1.0f : -1.0f) * 0.1963495f) + fH, -1.25f, 1.25f);
                    fRound2 = f;
                }
                i4++;
                fRound = fH;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0446  */
    /* JADX WARN: Code duplicated, block: B:103:0x044a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0476  */
    /* JADX WARN: Code duplicated, block: B:108:0x0491  */
    /* JADX WARN: Code duplicated, block: B:110:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:113:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:115:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:117:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:119:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x0533  */
    /* JADX WARN: Code duplicated, block: B:136:0x0435 A[EDGE_INSN: B:136:0x0435->B:98:0x0435 BREAK  A[LOOP:6: B:77:0x0378->B:97:0x0426], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x047c A[EDGE_INSN: B:140:0x047c->B:106:0x047c BREAK  A[LOOP:7: B:99:0x0440->B:105:0x0477], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x037f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0395  */
    /* JADX WARN: Code duplicated, block: B:83:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:84:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:87:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:90:0x03be  */
    /* JADX WARN: Code duplicated, block: B:91:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:94:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:95:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:96:0x041e  */
    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        float[] fArr;
        float[] fArr2;
        float[][] fArr3;
        char c;
        float f;
        float f2;
        int i;
        float[][] fArr4;
        Paint paint;
        int[] iArr;
        Paint paint2;
        Shader shader;
        int iF;
        int i2;
        char c2;
        int iA;
        int iF2;
        int i3;
        int i4;
        int i5;
        float f3;
        int i6;
        float f4;
        int i7;
        int i8;
        int i9;
        float f5;
        int i10;
        char c3;
        int i11;
        int length;
        float f6;
        char c4;
        Object obj;
        int[] iArr2;
        float f7;
        float f8;
        float fAbs;
        float f9;
        char c5 = 1;
        float f10 = c9382yv1.f;
        float fA = a(c9382yv1, c9382yv1.d() ? 1.7f : c9382yv1.e() ? 1.35f : 1.0f);
        float f11 = fA * 6.2831855f;
        double d = f11;
        float fSin = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        float fR = AbstractC6494o8.r(f10, 0.1f, 1.0f, this.n);
        float[] fArr5 = this.f;
        int length2 = fArr5.length;
        int i12 = 0;
        while (true) {
            fArr = this.h;
            fArr2 = this.g;
            if (i12 >= length2) {
                break;
            }
            int i13 = i12 * 3;
            float[] fArr6 = this.e;
            float f12 = fArr6[i13];
            float f13 = fArr6[i13 + 1];
            float f14 = fArr6[i13 + 2];
            float f15 = (f14 * fSin) + (f12 * fCos);
            float f16 = (f14 * fCos) + ((-f12) * fSin);
            float[] fArr7 = this.m;
            fArr7[0] = f15;
            fArr7[c5] = (f13 * 0.9510565f) - (f16 * 0.309017f);
            fArr5[i12] = (f15 * fR) + c9382yv1.a;
            fArr2[i12] = (fArr7[1] * fR) + c9382yv1.b;
            fArr[i12] = (f16 * 0.9510565f) + (f13 * 0.309017f);
            i12++;
            c5 = 1;
        }
        int iG = c9382yv1.g(-30178);
        int iF3 = c9382yv1.f(-19656);
        int i14 = 0;
        while (i14 < 4) {
            float f17 = i14 % 2 == 1 ? -1.0f : 1.0f;
            float f18 = c9382yv1.c * s[i14];
            int i15 = iG;
            float fB = AbstractC9316yf3.b((1.0f - (0.35f * f10)) * Math.abs((float) Math.sin((((i14 * 0.09f) + 0.35f) * f11 * f17) + u[i14])), 0.1f);
            canvas.save();
            Canvas canvas2 = canvas;
            canvas2.rotate((40.0f * fA * f17) + t[i14], c9382yv1.a, c9382yv1.b);
            canvas2.scale(1.0f, fB, c9382yv1.a, c9382yv1.b);
            Paint paint3 = c9650zv1.b;
            paint3.setShader(null);
            iG = i15;
            paint3.setColor(T93.e(iG, (int) (c9382yv1.c() * ((44 * f10) + 34))));
            paint3.setStrokeWidth(c9382yv1.c * 0.01f);
            canvas2.drawCircle(c9382yv1.a, c9382yv1.b, f18, paint3);
            Paint paint4 = c9650zv1.d;
            paint4.setShader(null);
            paint4.setStrokeWidth(c9382yv1.c * 0.009f);
            int i16 = 0;
            while (i16 < 56) {
                float f19 = f11;
                float f20 = (i16 * 6.2831855f) / 56;
                boolean z = i16 % 6 == 0;
                float f21 = f18 - (c9382yv1.c * (z ? 0.045f : 0.02f));
                float f22 = f10;
                paint4.setColor(T93.e(z ? iF3 : iG, (int) ((z ? 155 : 60) * c9382yv1.c())));
                double d2 = f20;
                canvas.drawLine((((float) Math.cos(d2)) * f21) + c9382yv1.a, (((float) Math.sin(d2)) * f21) + c9382yv1.b, (((float) Math.cos(d2)) * f18) + c9382yv1.a, (((float) Math.sin(d2)) * f18) + c9382yv1.b, paint4);
                i16++;
                i14 = i14;
                f11 = f19;
                canvas2 = canvas;
                f10 = f22;
                f18 = f18;
                fArr2 = fArr2;
                fArr = fArr;
                iF3 = iF3;
            }
            canvas.restore();
            i14++;
            fArr2 = fArr2;
            fArr = fArr;
            iF3 = iF3;
        }
        float f23 = f10;
        float[] fArr8 = fArr2;
        float[] fArr9 = fArr;
        int[] iArr3 = this.j;
        AbstractC0450Ei.s(0, iArr3);
        int i17 = 0;
        while (true) {
            fArr3 = this.i;
            float f24 = 0.5f;
            if (i17 >= 22) {
                break;
            }
            int i18 = i17 * 34;
            int i19 = 0;
            while (i19 < 33) {
                int i20 = i18 + i19;
                int i21 = i20 + 1;
                int i22 = AbstractC9316yf3.i((int) ((((fArr9[i20] + fArr9[i21]) * f24) + 1.0f) * f24 * 4), 0, 3);
                float[] fArr10 = fArr3[i22];
                int i23 = iArr3[i22];
                fArr10[i23] = fArr5[i20];
                fArr10[i23 + 1] = fArr8[i20];
                fArr10[i23 + 2] = fArr5[i21];
                fArr10[i23 + 3] = fArr8[i21];
                iArr3[i22] = i23 + 4;
                i19++;
                f24 = 0.5f;
            }
            i17++;
        }
        int iG2 = c9382yv1.g(-30178);
        int iF4 = c9382yv1.f(-19656);
        c9650zv1.c.setShader(null);
        int i24 = 0;
        while (true) {
            c = 0;
            if (i24 >= 4) {
                break;
            }
            int i25 = iArr3[i24];
            if (i25 != 0) {
                float f25 = i24 / 3.0f;
                Paint paint5 = c9650zv1.c;
                paint5.setColor(T93.e(i24 == 3 ? iF4 : iG2, (int) (c9382yv1.c() * ((205 * f25 * f25) + 28))));
                paint5.setStrokeWidth(AbstractC9316yf3.b(((f25 * 0.013f) + 0.008f) * this.n, 1.0f));
                canvas.drawLines(fArr3[i24], 0, i25, paint5);
            }
            i24++;
        }
        int i26 = AbstractC9316yf3.i((int) (f23 * 6.0f), 0, 6);
        float f26 = 0.0f;
        int i27 = -8029;
        if (i26 != this.p || c9382yv1.a != this.q || c9382yv1.b != this.r) {
            this.p = i26;
            this.q = c9382yv1.a;
            this.r = c9382yv1.b;
            this.o = new RadialGradient(c9382yv1.a, c9382yv1.b, (((i26 / 6.0f) * 0.17f) + 0.34f) * this.n, new int[]{T93.e(c9382yv1.a(-8029), 235), T93.e(c9382yv1.f(-19656), 210), T93.e(c9382yv1.g(-30178), 110), 0}, new float[]{0.0f, 0.22f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        }
        Paint paint6 = c9650zv1.a;
        paint6.setShader(this.o);
        canvas.drawCircle(c9382yv1.a, c9382yv1.b, this.n * 0.54f, paint6);
        paint6.setShader(null);
        int[] iArr4 = this.l;
        AbstractC0450Ei.s(0, iArr4);
        Paint paint7 = c9650zv1.e;
        paint7.setShader(null);
        if (!c9382yv1.d()) {
            if (c9382yv1.e()) {
                f2 = 1.9f;
            } else {
                f = 1.0f;
            }
            i = 0;
            while (true) {
                fArr4 = this.k;
                if (i < 54) {
                    break;
                }
                length = ((i / 22) + (i * 4)) % fArr5.length;
                f6 = fArr9[length];
                if (f6 >= -0.15f) {
                    float fC = Q93.c(i, 7) + (fA * f);
                    f7 = fC - ((int) fC);
                    if (f7 < f26) {
                        f8 = 1.0f;
                        f7 += 1.0f;
                    } else {
                        f8 = 1.0f;
                    }
                    fAbs = Math.abs(f7 - f26);
                    if (fAbs > 0.5f) {
                        fAbs = f8 - fAbs;
                    }
                    if (fAbs >= 0.06f) {
                        f9 = f26;
                    } else {
                        f9 = f8 - (fAbs / 0.06f);
                    }
                    if (f9 > 0.01f) {
                        obj = null;
                        iArr2 = iArr4;
                        c9650zv1.b(canvas, fArr5[length], fArr8[length], AbstractC6494o8.r(f9, 0.024f, 0.016f, this.n), c9382yv1.a(i27), c9382yv1.c());
                        c4 = 0;
                    } else {
                        iArr2 = iArr4;
                        obj = null;
                        c4 = 0;
                        int i28 = AbstractC9316yf3.i((int) ((f6 + 1.0f) * 0.5f * 3.0f), 0, 2);
                        float[] fArr11 = fArr4[i28];
                        int i29 = iArr2[i28];
                        fArr11[i29] = fArr5[length];
                        fArr11[i29 + 1] = fArr8[length];
                        iArr2[i28] = i29 + 2;
                    }
                } else {
                    c4 = c;
                    obj = null;
                    iArr2 = iArr4;
                }
                paint7 = paint7;
                iArr4 = iArr2;
                paint6 = paint6;
                f26 = 0.0f;
                i27 = -8029;
                c = c4;
                i++;
            }
            paint = paint7;
            iArr = iArr4;
            paint2 = paint6;
            shader = null;
            iF = c9382yv1.f(-19656);
            i2 = 0;
            while (true) {
                c2 = 29884;
                if (i2 < 3) {
                    break;
                }
                i11 = iArr[i2];
                if (i11 != 0) {
                    float f27 = i2 / 2.0f;
                    paint.setColor(T93.e(iF, (int) (c9382yv1.c() * ((140 * f27) + 60))));
                    paint.setStrokeWidth(((f27 * 0.015f) + 0.018f) * this.n);
                    canvas.drawPoints(fArr4[i2], 0, i11, paint);
                }
                i2++;
                shader = null;
            }
            paint2.setShader(shader);
            iA = c9382yv1.a(-8029);
            iF2 = c9382yv1.f(-19656);
            i3 = 0;
            for (i4 = 7; i3 < i4; i4 = 7) {
                i5 = (i3 * 5) % 22;
                int i30 = (374761393 * i3) - 758613327;
                int i31 = (i30 ^ (i30 >>> 13)) * 1274126177;
                float f28 = (i3 * 0.37f) + ((((((i31 ^ (i31 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f) * 1.2f) + 1.4f) * fA);
                f3 = f28 - ((int) f28);
                if (f3 < 0.0f) {
                    f3 += 1.0f;
                }
                i6 = 34;
                f4 = f3 * 34;
                i7 = 0;
                for (i8 = 5; i7 < i8; i8 = 5) {
                    i9 = (((((int) f4) - i7) + i6) % i6) + (i5 * 34);
                    f5 = fArr9[i9];
                    if (f5 >= -0.1f) {
                        float f29 = 1.0f - (i7 / 5.0f);
                        float f30 = (f5 + 1.0f) * 0.5f;
                        if (i7 == 0) {
                            i10 = iF2;
                        } else {
                            iA = iF2;
                            i10 = iA;
                        }
                        paint2.setColor(T93.e(iA, (int) (c9382yv1.c() * AbstractC6494o8.r(f30, 0.6f, 0.4f, 235 * f29 * f29))));
                        c3 = 29884;
                        canvas.drawCircle(fArr5[i9], fArr8[i9], AbstractC6494o8.r(f29, 0.018f, 0.005f, this.n), paint2);
                    } else {
                        i10 = iF2;
                        c3 = c2;
                    }
                    i7++;
                    c2 = c3;
                    iA = iA;
                    iF2 = i10;
                    i5 = i5;
                    i6 = 34;
                }
                i3++;
            }
            L93.c(canvas, c9382yv1, c9650zv1, (c9382yv1.c * 0.9f) + c9382yv1.b);
        }
        f2 = 2.5f;
        f = f2;
        i = 0;
        while (true) {
            fArr4 = this.k;
            if (i < 54) {
                break;
                break;
            }
            length = ((i / 22) + (i * 4)) % fArr5.length;
            f6 = fArr9[length];
            if (f6 >= -0.15f) {
                float fC2 = Q93.c(i, 7) + (fA * f);
                f7 = fC2 - ((int) fC2);
                if (f7 < f26) {
                    f8 = 1.0f;
                    f7 += 1.0f;
                } else {
                    f8 = 1.0f;
                }
                fAbs = Math.abs(f7 - f26);
                if (fAbs > 0.5f) {
                    fAbs = f8 - fAbs;
                }
                if (fAbs >= 0.06f) {
                    f9 = f26;
                } else {
                    f9 = f8 - (fAbs / 0.06f);
                }
                if (f9 > 0.01f) {
                    obj = null;
                    iArr2 = iArr4;
                    c9650zv1.b(canvas, fArr5[length], fArr8[length], AbstractC6494o8.r(f9, 0.024f, 0.016f, this.n), c9382yv1.a(i27), c9382yv1.c());
                    c4 = 0;
                } else {
                    iArr2 = iArr4;
                    obj = null;
                    c4 = 0;
                    int i210 = AbstractC9316yf3.i((int) ((f6 + 1.0f) * 0.5f * 3.0f), 0, 2);
                    float[] fArr12 = fArr4[i210];
                    int i211 = iArr2[i210];
                    fArr12[i211] = fArr5[length];
                    fArr12[i211 + 1] = fArr8[length];
                    iArr2[i210] = i211 + 2;
                }
            } else {
                c4 = c;
                obj = null;
                iArr2 = iArr4;
            }
            paint7 = paint7;
            iArr4 = iArr2;
            paint6 = paint6;
            f26 = 0.0f;
            i27 = -8029;
            c = c4;
            i++;
        }
        paint = paint7;
        iArr = iArr4;
        paint2 = paint6;
        shader = null;
        iF = c9382yv1.f(-19656);
        i2 = 0;
        while (true) {
            c2 = 29884;
            if (i2 < 3) {
                break;
                break;
            }
            i11 = iArr[i2];
            if (i11 != 0) {
                float f210 = i2 / 2.0f;
                paint.setColor(T93.e(iF, (int) (c9382yv1.c() * ((140 * f210) + 60))));
                paint.setStrokeWidth(((f210 * 0.015f) + 0.018f) * this.n);
                canvas.drawPoints(fArr4[i2], 0, i11, paint);
            }
            i2++;
            shader = null;
        }
        paint2.setShader(shader);
        iA = c9382yv1.a(-8029);
        iF2 = c9382yv1.f(-19656);
        i3 = 0;
        while (i3 < i4) {
            i5 = (i3 * 5) % 22;
            int i32 = (374761393 * i3) - 758613327;
            int i33 = (i32 ^ (i32 >>> 13)) * 1274126177;
            float f211 = (i3 * 0.37f) + ((((((i33 ^ (i33 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f) * 1.2f) + 1.4f) * fA);
            f3 = f211 - ((int) f211);
            if (f3 < 0.0f) {
                f3 += 1.0f;
            }
            i6 = 34;
            f4 = f3 * 34;
            i7 = 0;
            while (i7 < i8) {
                i9 = (((((int) f4) - i7) + i6) % i6) + (i5 * 34);
                f5 = fArr9[i9];
                if (f5 >= -0.1f) {
                    float f212 = 1.0f - (i7 / 5.0f);
                    float f31 = (f5 + 1.0f) * 0.5f;
                    if (i7 == 0) {
                        i10 = iF2;
                    } else {
                        iA = iF2;
                        i10 = iA;
                    }
                    paint2.setColor(T93.e(iA, (int) (c9382yv1.c() * AbstractC6494o8.r(f31, 0.6f, 0.4f, 235 * f212 * f212))));
                    c3 = 29884;
                    canvas.drawCircle(fArr5[i9], fArr8[i9], AbstractC6494o8.r(f212, 0.018f, 0.005f, this.n), paint2);
                } else {
                    i10 = iF2;
                    c3 = c2;
                }
                i7++;
                c2 = c3;
                iA = iA;
                iF2 = i10;
                i5 = i5;
                i6 = 34;
            }
            i3++;
        }
        L93.c(canvas, c9382yv1, c9650zv1, (c9382yv1.c * 0.9f) + c9382yv1.b);
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void d(float f) {
        this.n = f * 0.58f;
        this.p = -1;
    }
}
