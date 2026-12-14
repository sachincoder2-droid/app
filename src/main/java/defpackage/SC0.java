package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SC0 {
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public final Paint D;
    public final Paint E;
    public final RadialGradient F;
    public final RadialGradient G;
    public final Paint H;
    public final Paint I;
    public final Matrix J;
    public final TextPaint K;
    public final TextPaint L;
    public final TextPaint M;
    public final TextPaint N;
    public final TextPaint O;
    public final Matrix P;
    public LinearGradient Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public final float[] W;
    public float X;
    public float Y;
    public final Xh3[] Z;
    public C7588sD0 a;
    public C5410k52 b;
    public boolean c = true;
    public float[] d = new float[0];
    public float[] e = new float[0];
    public final float[] f = new float[28];
    public final float[] g = new float[2];
    public final float[] h = new float[88];
    public final float[] i = new float[88];
    public final float[] j = new float[6];
    public final float[] k = new float[6];
    public final float[] l = new float[6];
    public final float[] m = new float[6];
    public final float[] n = new float[6];
    public final float[] o = new float[7];
    public final float[] p = new float[7];
    public final float[] q = new float[7];
    public final float[] r = new float[7];
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    public SC0() {
        int iN = Qh3.n(AbstractC7053qD0.a);
        this.s = iN;
        int iN2 = Qh3.n(AbstractC7053qD0.b);
        this.t = iN2;
        int iN3 = Qh3.n(AbstractC7053qD0.c);
        this.u = iN3;
        int iN4 = Qh3.n(AbstractC7053qD0.d);
        this.v = iN4;
        this.w = Qh3.n(AbstractC7053qD0.f);
        int iN5 = Qh3.n(AbstractC7053qD0.g);
        int iN6 = Qh3.n(AbstractC7053qD0.h);
        this.x = iN6;
        this.y = Qh3.n(AbstractC7053qD0.i);
        this.z = Qh3.n(AbstractC7053qD0.j);
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setColor(iN3);
        this.A = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(iN2);
        this.B = paint2;
        Paint paint3 = new Paint(1);
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        this.C = paint3;
        Paint paint4 = new Paint(1);
        paint4.setStyle(style);
        this.D = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(style2);
        paint5.setColor(iN5);
        this.E = paint5;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{AbstractC3697dg3.e(0.55f, iN2), AbstractC3697dg3.e(0.22f, iN2), AbstractC3697dg3.e(0.06f, iN2), AbstractC3697dg3.e(0.0f, iN)}, new float[]{0.0f, 0.3f, 0.65f, 1.0f}, tileMode);
        this.F = radialGradient;
        RadialGradient radialGradient2 = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{iN6, AbstractC3697dg3.e(0.95f, iN3), AbstractC3697dg3.e(0.85f, iN2), AbstractC3697dg3.e(0.0f, iN)}, new float[]{0.0f, 0.25f, 0.55f, 1.0f}, tileMode);
        this.G = radialGradient2;
        Paint paint6 = new Paint();
        paint6.setStyle(style2);
        paint6.setShader(radialGradient);
        this.H = paint6;
        Paint paint7 = new Paint();
        paint7.setStyle(style2);
        paint7.setShader(radialGradient2);
        this.I = paint7;
        this.J = new Matrix();
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(iN4);
        this.K = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        textPaint2.setColor(iN2);
        textPaint2.setStyle(style);
        textPaint2.setStrokeJoin(Paint.Join.ROUND);
        textPaint2.setStrokeCap(cap);
        this.L = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        textPaint3.setColor(iN4);
        Paint.Align align = Paint.Align.CENTER;
        textPaint3.setTextAlign(align);
        this.M = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        textPaint4.setTextAlign(align);
        this.N = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        textPaint5.setColor(iN4);
        textPaint5.setTextAlign(align);
        this.O = textPaint5;
        this.P = new Matrix();
        this.W = new float[7];
        this.Z = new Xh3[5];
    }

    public static final StaticLayout f(String str, int i, SC0 sc0, TextPaint textPaint) {
        return StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, i).setAlignment(Layout.Alignment.ALIGN_CENTER).setBreakStrategy(2).setLineSpacing(sc0.T, 1.0f).setIncludePad(false).build();
    }

    public static final float i(ZA2 za2) {
        if (!Xa3.n(za2.a.h)) {
            return C3298cB2.c(za2.a.h);
        }
        return 0.0f;
    }

    public final void a(Canvas canvas, C7856tD0 c7856tD0, float f) {
        float f2;
        float f3;
        int i;
        int i2;
        int i3;
        float f4;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        int i4;
        Paint paint;
        Paint paint2;
        float f5;
        float[] fArr5;
        float[] fArr6;
        float[] fArr7;
        float[] fArr8;
        float[] fArr9;
        int[] iArr;
        Paint paint3;
        float f6;
        int i5;
        int[] iArr2;
        int i6;
        float[] fArr10;
        float[] fArr11;
        float f7;
        float f8;
        float f9;
        float fExp;
        C7588sD0 c7588sD0 = this.a;
        if (c7588sD0 == null) {
            return;
        }
        d();
        float f10 = c7856tD0.i;
        int i7 = this.x;
        float f11 = 1.0f;
        int i8 = this.u;
        float f12 = c7588sD0.f;
        float f13 = c7588sD0.e;
        if (f10 > 0.001f) {
            int i9 = 0;
            while (true) {
                fArr5 = this.n;
                fArr6 = this.m;
                fArr7 = this.l;
                fArr8 = this.k;
                fArr9 = this.j;
                if (i9 >= 6) {
                    break;
                }
                float f14 = (f11 - (i9 / 5.0f)) * 0.3f;
                float f15 = c7856tD0.l;
                if (f15 <= 0.0f) {
                    f8 = 0.0f;
                    f7 = 1.0f;
                } else {
                    f7 = 1.0f;
                    f8 = (f15 - f14) / (1.0f - f14);
                    if (f8 < 0.0f) {
                        f8 = 0.0f;
                    } else if (f8 > 1.0f) {
                        f8 = 1.0f;
                    }
                }
                fArr9[i9] = (f7 - f8) * c7856tD0.j;
                double d = f8 * 1.2f;
                float f16 = f13;
                float f17 = f12;
                fArr8[i9] = (float) Math.cos(d);
                fArr7[i9] = (float) Math.sin(d);
                float f18 = (f8 - 0.75f) / 0.25f;
                if (f18 < 0.0f) {
                    f18 = 0.0f;
                    f9 = 1.0f;
                } else {
                    f9 = 1.0f;
                    if (f18 > 1.0f) {
                        f18 = 1.0f;
                    }
                }
                fArr6[i9] = f9 - f18;
                float f19 = c7856tD0.p;
                if (f19 >= 0.0f) {
                    float f20 = ((f19 * 1.1f) - C7588sD0.P[i9]) / 0.14f;
                    fExp = (((float) Math.exp((-f20) * f20)) * 1.6f) + 1.0f;
                } else {
                    fExp = 1.0f;
                }
                fArr5[i9] = fExp;
                i9++;
                f12 = f17;
                f13 = f16;
                f11 = 1.0f;
            }
            f2 = f13;
            float f21 = f12;
            int i10 = 0;
            while (true) {
                int i11 = c7588sD0.k;
                iArr = c7588sD0.n;
                if (i10 >= i11) {
                    break;
                }
                int i12 = iArr[i10];
                float f22 = fArr9[i12];
                float f23 = c7588sD0.l[i10] * f22;
                float f24 = c7588sD0.m[i10] * f22;
                float[] fArr12 = this.d;
                int i13 = i10 * 2;
                fArr12[i13] = ((fArr8[i12] * f23) + f2) - (fArr7[i12] * f24);
                fArr12[i13 + 1] = (f24 * fArr8[i12]) + (f23 * fArr7[i12]) + f21;
                i10++;
            }
            float f25 = c7856tD0.h;
            int i14 = 2;
            float[] fArr13 = c7856tD0.f;
            if (f25 > 0.001f) {
                int i15 = c7588sD0.q;
                int i16 = 0;
                while (i16 < i15) {
                    int[] iArr3 = c7588sD0.r;
                    if (iArr3 == null) {
                        iArr3 = null;
                    }
                    int i17 = iArr3[i16];
                    int[] iArr4 = c7588sD0.s;
                    if (iArr4 == null) {
                        iArr4 = null;
                    }
                    int i18 = iArr4[i16];
                    float[] fArr14 = this.e;
                    int i19 = i16 * 4;
                    int i20 = i15;
                    float[] fArr15 = this.d;
                    int i21 = i17 * 2;
                    fArr14[i19] = fArr15[i21];
                    fArr14[i19 + 1] = fArr15[i21 + 1];
                    fArr14[i19 + 2] = i18 < 0 ? f2 : fArr15[i18 * 2];
                    fArr14[i19 + 3] = i18 < 0 ? f21 : fArr15[(i18 * 2) + 1];
                    i16++;
                    i15 = i20;
                }
                int i22 = 0;
                for (int i23 = 6; i22 < i23; i23 = 6) {
                    int i24 = c7588sD0.u[i22];
                    if (i24 != 0) {
                        float f26 = c7856tD0.h * 0.2f * fArr13[i22] * c7856tD0.i * c7856tD0.k * fArr6[i22] * fArr5[i22];
                        if (f26 > 0.004f) {
                            Paint paint4 = this.B;
                            paint4.setAlpha((int) (Math.min(0.6f, f26) * 255.0f));
                            canvas.drawLines(this.e, c7588sD0.t[i22] * 4, i24 * 4, paint4);
                        }
                    }
                    i22++;
                }
            }
            int i25 = 0;
            while (true) {
                paint3 = this.A;
                f6 = c7588sD0.c;
                if (i25 >= 6) {
                    break;
                }
                float f27 = fArr13[i25] * c7856tD0.i * c7856tD0.k * fArr6[i25] * fArr5[i25];
                if (f27 > 0.004f) {
                    float f28 = (c7856tD0.g[i25] * 0.6f) + 1.0f;
                    int i26 = 0;
                    while (i26 < i14) {
                        int i27 = i7;
                        int i28 = 0;
                        while (i28 < 3) {
                            int i29 = (((i25 * 2) + i26) * 3) + i28;
                            int i30 = c7588sD0.p[i29];
                            if (i30 != 0) {
                                float fSin = (c7856tD0.a ? 1.0f : (((float) Math.sin((i28 * 2.09f) + (2.1f * f))) * 0.28f) + 0.72f) * 0.85f * f27;
                                if (fSin < 0.0f) {
                                    fSin = 0.0f;
                                } else if (fSin > 1.0f) {
                                    fSin = 1.0f;
                                }
                                int i31 = c7588sD0.o[i29] * 2;
                                if (i26 == 1) {
                                    paint3.setColor(i8);
                                    paint3.setAlpha((int) (fSin * 255.0f * 0.12f));
                                    paint3.setStrokeWidth(7.0f * f6 * f28);
                                    canvas.drawPoints(this.d, i31, i30 * 2, paint3);
                                }
                                paint3.setColor(i8);
                                paint3.setAlpha((int) (fSin * 255.0f));
                                paint3.setStrokeWidth((i26 == 1 ? 2.7f : 1.7f) * f6 * f28);
                                canvas.drawPoints(this.d, i31, i30 * 2, paint3);
                            } else {
                                iArr = iArr;
                                fArr13 = fArr13;
                            }
                            i28++;
                            f27 = f27;
                            fArr6 = fArr6;
                            fArr13 = fArr13;
                            iArr = iArr;
                        }
                        i26++;
                        i7 = i27;
                        i14 = 2;
                    }
                    iArr2 = iArr;
                    i6 = i7;
                    fArr10 = fArr6;
                    fArr11 = fArr13;
                } else {
                    iArr2 = iArr;
                    i6 = i7;
                    fArr10 = fArr6;
                    fArr11 = fArr13;
                }
                i25++;
                fArr5 = fArr5;
                i7 = i6;
                fArr6 = fArr10;
                fArr13 = fArr11;
                iArr = iArr2;
                i14 = 2;
            }
            int[] iArr5 = iArr;
            int i32 = i7;
            float[] fArr16 = fArr6;
            float[] fArr17 = fArr13;
            f4 = 0.6f;
            float f29 = c7856tD0.o;
            if (f29 <= 0.0f) {
                i5 = i8;
                f4 = 0.6f;
                f3 = f21;
                i3 = 0;
            } else {
                int[] iArr6 = c7588sD0.w;
                if (iArr6 == null) {
                    iArr6 = null;
                }
                float length = f29 * iArr6.length;
                int iFloor = (int) Math.floor(length);
                int[] iArr7 = c7588sD0.w;
                if (iArr7 == null) {
                    iArr7 = null;
                }
                int length2 = iArr7.length;
                int i33 = iFloor > length2 ? length2 : iFloor;
                float fMin = 1.0f;
                int i34 = 0;
                while (i34 < i33) {
                    int[] iArr8 = c7588sD0.w;
                    if (iArr8 == null) {
                        iArr8 = null;
                    }
                    int i35 = iArr8[i34];
                    int i36 = i34 * 2;
                    float[] fArr18 = this.d;
                    int i37 = i35 * 2;
                    float f30 = fArr18[i37];
                    int i38 = i8;
                    float[] fArr19 = this.f;
                    fArr19[i36] = f30;
                    fArr19[i36 + 1] = fArr18[i37 + 1];
                    int i39 = iArr5[i35];
                    fMin = Math.min(fMin, fArr17[i39] * fArr16[i39]);
                    i34++;
                    i8 = i38;
                }
                i5 = i8;
                float f31 = c7856tD0.i * fMin;
                float f32 = f31 < 0.0f ? 0.0f : f31 > 1.0f ? 1.0f : f31;
                float f33 = c7588sD0.c;
                if (i33 <= 0 || f32 <= 0.004f) {
                    f3 = f21;
                    i3 = 0;
                } else {
                    i3 = 0;
                    f3 = f21;
                    g(canvas, this.f, i33, f32, f33);
                }
                int[] iArr9 = c7588sD0.w;
                if (i33 < (iArr9 != null ? iArr9 : null).length) {
                    if (iArr9 == null) {
                        iArr9 = null;
                    }
                    int i40 = iArr9[i33];
                    float f34 = length - i33;
                    float f35 = c7856tD0.i;
                    int i41 = iArr5[i40];
                    float f36 = f35 * fArr17[i41] * fArr16[i41];
                    if (f36 < 0.0f) {
                        f36 = 0.0f;
                    } else if (f36 > 1.0f) {
                        f36 = 1.0f;
                    }
                    float f37 = f34 * f36;
                    if (f37 > 0.004f) {
                        float[] fArr20 = this.d;
                        int i42 = i40 * 2;
                        float f38 = fArr20[i42];
                        float[] fArr21 = this.g;
                        fArr21[i3] = f38;
                        fArr21[1] = fArr20[i42 + 1];
                        g(canvas, fArr21, 1, f37, f33);
                    }
                }
            }
            if (c7856tD0.m <= 0.004f) {
                i2 = i32;
                i = i5;
            } else {
                int i43 = i3;
                int i44 = i43;
                int i45 = i44;
                while (i43 < c7588sD0.x) {
                    float f39 = c7588sD0.z[i43] - 1;
                    float f40 = 1.5f + f39;
                    float f41 = ((c7856tD0.n * c7588sD0.C[i43]) + c7588sD0.B[i43]) % f40;
                    if (f41 < 0.0f) {
                        f41 += f40;
                    }
                    float f42 = f41;
                    if (f42 < f39) {
                        if (h(c7588sD0, i43, f42, this.h, i45)) {
                            i45++;
                        }
                        float f43 = f42 - 0.18f;
                        if (f43 >= 0.0f) {
                            if (h(c7588sD0, i43, f43, this.i, i44)) {
                                i44++;
                            }
                        }
                    }
                    i43++;
                }
                float f44 = c7856tD0.m * c7856tD0.i * c7856tD0.k;
                if (f44 < 0.0f) {
                    f44 = 0.0f;
                } else if (f44 > 1.0f) {
                    f44 = 1.0f;
                }
                i = i5;
                if (i44 > 0) {
                    paint3.setColor(i);
                    paint3.setAlpha((int) (f44 * 255.0f * 0.35f));
                    paint3.setStrokeWidth(2.2f * f6);
                    canvas.drawPoints(this.i, i3, i44 * 2, paint3);
                }
                if (i45 > 0) {
                    paint3.setColor(i);
                    float f45 = f44 * 255.0f;
                    paint3.setAlpha((int) (f45 * 0.25f));
                    paint3.setStrokeWidth(8.0f * f6);
                    int i46 = i45 * 2;
                    float[] fArr22 = this.h;
                    canvas.drawPoints(fArr22, i3, i46, paint3);
                    i2 = i32;
                    paint3.setColor(i2);
                    paint3.setAlpha((int) f45);
                    paint3.setStrokeWidth(f6 * 3.0f);
                    canvas.drawPoints(fArr22, i3, i46, paint3);
                } else {
                    i2 = i32;
                }
            }
        } else {
            f2 = f13;
            f3 = f12;
            i = i8;
            i2 = i7;
            i3 = 0;
            f4 = 0.6f;
        }
        float f46 = c7856tD0.l;
        double d2 = f46 * 1.2f;
        float fCos = (float) Math.cos(d2);
        float fSin2 = (float) Math.sin(d2);
        int i47 = i3;
        while (true) {
            fArr = this.r;
            fArr2 = this.p;
            fArr3 = this.o;
            fArr4 = this.q;
            i4 = 7;
            if (i47 >= 7) {
                break;
            }
            if (i47 >= c7856tD0.t || c7856tD0.v <= 0.001f) {
                f5 = f3;
                fArr4[i47] = 0.0f;
            } else {
                float f47 = c7856tD0.u[i47];
                float fB = AbstractC5838lg3.b(f47) - 1.0f;
                float f48 = (fB * 1.4f * fB) + (2.4f * fB * fB * fB) + 1.0f;
                float f49 = c7588sD0.G[i47];
                float fC = AbstractC6494o8.c(c7588sD0.E[i47], f49, f48, f49);
                float f50 = c7588sD0.H[i47];
                float fC2 = AbstractC6494o8.c(c7588sD0.F[i47], f50, f48, f50);
                if (f46 > 0.0f) {
                    float f51 = 1.0f - f46;
                    float f52 = ((fC * fCos) - (fC2 * fSin2)) * f51;
                    fC2 = AbstractC6494o8.r(fC2, fCos, fC * fSin2, f51);
                    fC = f52;
                }
                fArr3[i47] = f2 + fC;
                f5 = f3;
                fArr2[i47] = fC2 + f5;
                fArr4[i47] = AbstractC5838lg3.b(c7856tD0.v * AbstractC5838lg3.b(f47 / 0.25f) * (1.0f - AbstractC5838lg3.b((f46 - 0.7f) / 0.3f)));
                float fB2 = AbstractC5838lg3.b(AbstractC5838lg3.b(f47 / f4)) - 1.0f;
                fArr[i47] = (1.0f - (f46 * 0.5f)) * ((((1.4f * fB2 * fB2) + (2.4f * fB2 * fB2 * fB2) + 1.0f) * 0.4f) + f4);
            }
            i47++;
            f3 = f5;
            i2 = i2;
            i = i;
        }
        int i48 = i;
        int i49 = i2;
        float f53 = f3;
        int i50 = 0;
        while (true) {
            paint = this.D;
            paint2 = this.C;
            if (i50 >= i4) {
                break;
            }
            float f54 = fArr4[i50];
            if (f54 > 0.004f) {
                float f55 = c7588sD0.I * fArr[i50];
                paint2.setColor(this.s);
                float f56 = f54 * 255.0f;
                paint2.setAlpha((int) (0.78f * f56));
                canvas.drawCircle(fArr3[i50], fArr2[i50], f55, paint2);
                paint.setColor(this.t);
                paint.setAlpha((int) (f56 * f4));
                canvas.drawCircle(fArr3[i50], fArr2[i50], f55, paint);
            }
            i50++;
            i4 = 7;
        }
        float f57 = c7588sD0.j * c7856tD0.c;
        float fR = AbstractC6494o8.r(c7856tD0.d, 1.6f, 3.0f, f57);
        Matrix matrix = this.J;
        matrix.setScale(fR, fR);
        float f58 = f2;
        matrix.postTranslate(f58, f53);
        this.F.setLocalMatrix(matrix);
        Paint paint5 = this.H;
        float f59 = (c7856tD0.d * 0.5f) + 0.15f;
        paint5.setAlpha((int) ((f59 >= 0.0f ? f59 > 1.0f ? 1.0f : f59 : 0.0f) * 255.0f));
        canvas.drawCircle(f58, f53, fR, paint5);
        float f60 = 1.3f * f57;
        matrix.setScale(f60, f60);
        matrix.postTranslate(f58, f53);
        this.G.setLocalMatrix(matrix);
        Paint paint6 = this.I;
        paint6.setAlpha(255);
        canvas.drawCircle(f58, f53, f60, paint6);
        if (c7856tD0.e > 0.001f) {
            paint.setColor(i48);
            paint.setAlpha((int) (c7856tD0.e * 81.6f));
            canvas.drawCircle(f58, f53, 1.18f * f57, paint);
        }
        paint2.setColor(i49);
        paint2.setAlpha(245);
        canvas.drawCircle(f58, f53, f57 * 0.28f, paint2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0079  */
    public final void b(Canvas canvas, C7588sD0 c7588sD0, int i, float f, float f2, float f3, boolean z) {
        float f4;
        float f5;
        Xh3 xh3 = this.Z[i];
        if (xh3 == null) {
            return;
        }
        float f6 = c7588sD0.a;
        StaticLayout staticLayout = (StaticLayout) xh3.b;
        float width = (f6 - staticLayout.getWidth()) / 2.0f;
        float height = f3 - (staticLayout.getHeight() / 2.0f);
        TextPaint textPaint = this.K;
        textPaint.setColor(this.v);
        TextPaint textPaint2 = this.L;
        textPaint2.setColor(this.t);
        float f7 = 255.0f;
        float f8 = 40.8f;
        float f9 = 0.0f;
        float f10 = 1.0f;
        StaticLayout staticLayout2 = (StaticLayout) xh3.c;
        if (!z || f >= 1.0f) {
            if (f2 < 0.0f) {
                f10 = 0.0f;
            } else if (f2 <= 1.0f) {
                f10 = f2;
            }
            textPaint2.setAlpha((int) (f10 * 40.8f));
            textPaint.setAlpha((int) (f10 * 255.0f));
            canvas.save();
            canvas.translate(width, height);
            staticLayout2.draw(canvas);
            staticLayout.draw(canvas);
            canvas.restore();
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = xh3.a;
            if (i2 >= i3) {
                return;
            }
            if (i3 <= 0 || i2 < 0 || i2 >= i3) {
                f4 = f9;
            } else {
                if (f < f9) {
                    f5 = f9;
                } else {
                    f5 = f > 1.0f ? 1.0f : f;
                }
                f4 = ((((i3 - 1) + 1.6f) * f5) - i2) / 1.6f;
                if (f4 < f9) {
                    f4 = f9;
                } else if (f4 > 1.0f) {
                    f4 = 1.0f;
                }
            }
            if (f4 > 0.004f) {
                float f11 = f4 * f2;
                if (f11 < f9) {
                    f11 = f9;
                } else if (f11 > 1.0f) {
                    f11 = 1.0f;
                }
                textPaint2.setAlpha((int) (f11 * f8));
                textPaint.setAlpha((int) (f11 * f7));
                canvas.save();
                canvas.translate(width, ((1.0f - f4) * this.Y) + height);
                int i4 = i2 * 4;
                float[] fArr = (float[]) xh3.d;
                canvas.clipRect(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]);
                staticLayout2.draw(canvas);
                staticLayout.draw(canvas);
                canvas.restore();
            }
            i2++;
            f7 = 255.0f;
            f8 = 40.8f;
            f9 = 0.0f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    public final void c(Canvas canvas, C7856tD0 c7856tD0, float f) {
        float f2;
        C5410k52 c5410k52;
        float f3;
        float height;
        StaticLayout staticLayout;
        Object obj;
        C7588sD0 c7588sD0 = this.a;
        if (c7588sD0 == null) {
            return;
        }
        d();
        C5410k52 c5410k53 = this.b;
        int i = this.v;
        float f4 = 0.0f;
        if (c5410k53 != null) {
            int i2 = 0;
            while (i2 < 7) {
                float f5 = this.q[i2];
                float[] fArr = this.r;
                float f6 = fArr[i2];
                float f7 = f5 * f6;
                if (f7 > 0.02f) {
                    Paint paint = this.O;
                    paint.setTextSize(this.W[i2] * f6);
                    paint.setColor(i);
                    if (f7 < f4) {
                        f7 = f4;
                    } else if (f7 > 1.0f) {
                        f7 = 1.0f;
                    }
                    paint.setAlpha((int) (f7 * 255.0f * 0.92f));
                    if (i2 >= 0) {
                        List list = (List) c5410k53.R;
                        if (i2 <= AbstractC6820pM.f(list)) {
                            obj = list.get(i2);
                        } else {
                            obj = "";
                        }
                    } else {
                        obj = "";
                    }
                    canvas.drawText((String) obj, this.o[i2], (paint.getTextSize() * 0.35f) + (c7588sD0.J * fArr[i2]) + this.p[i2], paint);
                }
                i2++;
                f4 = 0.0f;
            }
        }
        if (c7856tD0.b > 0.001f) {
            f2 = 0.0f;
            b(canvas, c7588sD0, 0, 1.0f, AbstractC6494o8.r(c7856tD0.a ? 0.0f : (float) Math.sin((6.2831855f * f) / 3.0f), 0.18f, 0.82f, c7856tD0.b), c7588sD0.L, false);
        } else {
            f2 = 0.0f;
        }
        int i3 = c7856tD0.w;
        TextPaint textPaint = this.M;
        float f8 = c7588sD0.M;
        if (1 <= i3 && i3 < 5 && c7856tD0.y > 0.001f) {
            if (i3 == 4) {
                float textSize = (textPaint.getTextSize() * 0.55f) + f8;
                Xh3 xh3 = this.Z[4];
                height = (((xh3 == null || (staticLayout = (StaticLayout) xh3.b) == null) ? 0 : staticLayout.getHeight()) / 2.0f) + textSize;
            } else {
                height = c7588sD0.L;
            }
            b(canvas, c7588sD0, c7856tD0.w, c7856tD0.x, c7856tD0.y, height, !c7856tD0.a);
        }
        if (c7856tD0.z <= 0.001f || (c5410k52 = this.b) == null) {
            return;
        }
        canvas.save();
        float f9 = c7856tD0.A;
        float f10 = c7588sD0.e;
        canvas.scale(f9, f9, f10, f8);
        textPaint.setColor(i);
        float f11 = c7856tD0.z;
        if (f11 < f2) {
            f11 = f2;
        } else if (f11 > 1.0f) {
            f11 = 1.0f;
        }
        textPaint.setAlpha((int) (f11 * 214.2f));
        String str = (String) c5410k52.Q;
        canvas.drawText(str, f10, f8, textPaint);
        LinearGradient linearGradient = this.Q;
        float f12 = c7856tD0.B;
        if (f2 <= f12 && f12 <= 1.0f && linearGradient != null) {
            float f13 = this.X;
            Matrix matrix = this.P;
            float f14 = this.R;
            matrix.setTranslate(((f13 + f14) * f12) + ((f10 - (f13 / 2.0f)) - f14), f2);
            linearGradient.setLocalMatrix(matrix);
            Paint paint2 = this.N;
            float f15 = c7856tD0.z;
            if (f15 < f2) {
                f3 = f2;
            } else {
                f3 = f15 > 1.0f ? 1.0f : f15;
            }
            paint2.setAlpha((int) (f3 * 255.0f));
            canvas.drawText(str, f10, f8, paint2);
        }
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    public final void d() {
        C7588sD0 c7588sD0;
        C5410k52 c5410k52;
        Object obj;
        if (!this.c || (c7588sD0 = this.a) == null || (c5410k52 = this.b) == null) {
            return;
        }
        float f = c7588sD0.O * 2.0f;
        float f2 = c7588sD0.a;
        int i = (int) (f2 - f);
        if (i < 1) {
            i = 1;
        }
        Xh3 xh3E = e(i, (String) c5410k52.O);
        Xh3[] xh3Arr = this.Z;
        xh3Arr[0] = xh3E;
        int i2 = 0;
        while (true) {
            Object obj2 = "";
            if (i2 >= 4) {
                break;
            }
            int i3 = i2 + 1;
            if (i2 >= 0) {
                List list = (List) c5410k52.P;
                if (i2 <= AbstractC6820pM.f(list)) {
                    obj2 = list.get(i2);
                }
            }
            xh3Arr[i3] = e(i, (String) obj2);
            i2 = i3;
        }
        float fMin = Math.min(this.U, c7588sD0.N);
        TextPaint textPaint = this.M;
        textPaint.setTextSize(fMin);
        String str = (String) c5410k52.Q;
        float fMeasureText = textPaint.measureText(str);
        float f3 = f2 * 0.86f;
        if (fMeasureText > f3 && fMeasureText > 0.0f) {
            textPaint.setTextSize((fMin * f3) / fMeasureText);
        }
        TextPaint textPaint2 = this.N;
        textPaint2.setTextSize(textPaint.getTextSize());
        float fMeasureText2 = textPaint.measureText(str);
        this.X = fMeasureText2;
        this.R = Math.max(fMeasureText2 * 0.45f, 1.0f);
        float f4 = this.R;
        int i4 = this.u;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f4, 0.0f, new int[]{AbstractC3697dg3.e(0.0f, i4), AbstractC3697dg3.e(0.7f, i4), this.x, AbstractC3697dg3.e(0.7f, i4), AbstractC3697dg3.e(0.0f, i4)}, new float[]{0.0f, 0.3f, 0.5f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
        this.Q = linearGradient;
        textPaint2.setShader(linearGradient);
        for (int i5 = 0; i5 < 7; i5++) {
            TextPaint textPaint3 = this.O;
            textPaint3.setTextSize(this.V);
            if (i5 >= 0) {
                List list2 = (List) c5410k52.R;
                if (i5 <= AbstractC6820pM.f(list2)) {
                    obj = list2.get(i5);
                } else {
                    obj = "";
                }
            } else {
                obj = "";
            }
            float fMeasureText3 = textPaint3.measureText((String) obj);
            float f5 = c7588sD0.K;
            this.W[i5] = (fMeasureText3 <= f5 || fMeasureText3 <= 0.0f) ? this.V : (this.V * f5) / fMeasureText3;
        }
        this.c = false;
    }

    public final Xh3 e(int i, String str) {
        float primaryHorizontal;
        TextPaint textPaint = this.K;
        StaticLayout staticLayoutF = f(str, i, this, textPaint);
        StaticLayout staticLayoutF2 = f(str, i, this, this.L);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            while (i2 < str.length() && Qg3.j(str.charAt(i2))) {
                i2++;
            }
            if (i2 >= str.length()) {
                break;
            }
            int i3 = i2;
            while (i3 < str.length() && !Qg3.j(str.charAt(i3))) {
                i3++;
            }
            arrayList.add(Integer.valueOf(i2));
            arrayList2.add(Integer.valueOf(i3));
            i2 = i3;
        }
        int size = arrayList.size();
        float[] fArr = new float[size * 4];
        int[] iArr = new int[size];
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                break;
            }
            int lineForOffset = staticLayoutF.getLineForOffset(((Number) arrayList.get(i4)).intValue());
            iArr[i4] = lineForOffset;
            float primaryHorizontal2 = staticLayoutF.getPrimaryHorizontal(((Number) arrayList.get(i4)).intValue());
            if (staticLayoutF.getLineForOffset(((Number) arrayList2.get(i4)).intValue()) == lineForOffset) {
                primaryHorizontal = staticLayoutF.getPrimaryHorizontal(((Number) arrayList2.get(i4)).intValue());
            } else {
                float fMeasureText = textPaint.measureText(str, ((Number) arrayList.get(i4)).intValue(), ((Number) arrayList2.get(i4)).intValue());
                primaryHorizontal = staticLayoutF.getParagraphDirection(lineForOffset) < 0 ? primaryHorizontal2 - fMeasureText : fMeasureText + primaryHorizontal2;
            }
            int i5 = i4 * 4;
            fArr[i5] = Math.min(primaryHorizontal2, primaryHorizontal);
            fArr[i5 + 2] = Math.max(primaryHorizontal2, primaryHorizontal);
            fArr[i5 + 1] = lineForOffset != 0 ? staticLayoutF.getLineTop(lineForOffset) : -100000.0f;
            fArr[i5 + 3] = lineForOffset == staticLayoutF.getLineCount() + (-1) ? 100000.0f : staticLayoutF.getLineBottom(lineForOffset);
            i4++;
        }
        float[] fArr2 = new float[size];
        for (int i6 = 0; i6 < size; i6++) {
            fArr2[i6] = fArr[i6 * 4];
        }
        float[] fArr3 = new float[size];
        for (int i7 = 0; i7 < size; i7++) {
            fArr3[i7] = fArr[(i7 * 4) + 2];
        }
        for (int i8 = 0; i8 < size; i8++) {
            float fMax = -100000.0f;
            float fMin = 100000.0f;
            for (int i9 = 0; i9 < size; i9++) {
                if (i9 != i8 && iArr[i9] == iArr[i8]) {
                    float f = fArr3[i9];
                    float f2 = fArr2[i8];
                    if (f <= f2 + 0.5f) {
                        fMax = Math.max(fMax, (f + f2) / 2.0f);
                    }
                    float f3 = fArr2[i9];
                    float f4 = fArr3[i8];
                    if (f3 >= f4 - 0.5f) {
                        fMin = Math.min(fMin, (f3 + f4) / 2.0f);
                    }
                }
            }
            int i10 = i8 * 4;
            fArr[i10] = fMax;
            fArr[i10 + 2] = fMin;
        }
        return new Xh3(staticLayoutF, staticLayoutF2, fArr, size);
    }

    public final void g(Canvas canvas, float[] fArr, int i, float f, float f2) {
        Paint paint = this.A;
        int i2 = this.w;
        paint.setColor(i2);
        float f3 = f * 255.0f;
        paint.setAlpha((int) (0.22f * f3));
        paint.setStrokeWidth(9.0f * f2);
        int i3 = i * 2;
        canvas.drawPoints(fArr, 0, i3, paint);
        paint.setColor(i2);
        paint.setAlpha((int) f3);
        paint.setStrokeWidth(f2 * 3.4f);
        canvas.drawPoints(fArr, 0, i3, paint);
    }

    public final boolean h(C7588sD0 c7588sD0, int i, float f, float[] fArr, int i2) {
        int i3 = (int) f;
        float f2 = f - i3;
        int i4 = c7588sD0.y[i];
        if (i3 + 1 >= c7588sD0.z[i]) {
            return false;
        }
        int[] iArr = c7588sD0.A;
        int i5 = i4 + i3;
        int i6 = (iArr != null ? iArr : null)[i5];
        if (iArr == null) {
            iArr = null;
        }
        int i7 = iArr[i5 + 1];
        float f3 = c7588sD0.e;
        float f4 = i6 < 0 ? f3 : this.d[i6 * 2];
        float f5 = c7588sD0.f;
        float f6 = i6 < 0 ? f5 : this.d[(i6 * 2) + 1];
        if (i7 >= 0) {
            f3 = this.d[i7 * 2];
        }
        if (i7 >= 0) {
            f5 = this.d[(i7 * 2) + 1];
        }
        int i8 = i2 * 2;
        fArr[i8] = AbstractC6494o8.c(f3, f4, f2, f4);
        fArr[i8 + 1] = AbstractC6494o8.c(f5, f6, f2, f6);
        return true;
    }
}
