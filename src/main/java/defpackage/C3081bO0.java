package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: renamed from: bO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3081bO0 extends AbstractC0296Cv1 {
    public final /* synthetic */ int e;
    public final Path f;
    public final Path g;
    public RadialGradient h;
    public int i;
    public float j;
    public float k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3081bO0(int i) {
        super(EnumC0400Dv1.LIQUID_CORE);
        this.e = i;
        switch (i) {
            case 1:
                super(EnumC0400Dv1.PULSE_REACTOR);
                this.f = new Path();
                this.g = new Path();
                this.i = -1;
                this.j = Float.NaN;
                this.k = Float.NaN;
                break;
            default:
                this.f = new Path();
                this.g = new Path();
                this.i = -1;
                this.j = Float.NaN;
                this.k = Float.NaN;
                break;
        }
    }

    public static void e(Path path, C9382yv1 c9382yv1, float f, float f2, float f3, float f4) {
        path.reset();
        for (int i = 0; i < 72; i++) {
            float f5 = (i * 6.2831855f) / 72;
            float fR = AbstractC6494o8.r(0.04f * f3, (float) Math.sin((1.7f * f2) + (7.0f * f5) + f4), (0.056f * f3 * ((float) Math.sin(((5.0f * f5) - (3.0f * f2)) + f4))) + (0.08f * f3 * ((float) Math.sin((2.0f * f2) + (f5 * 3.0f) + f4))) + 1.0f, f);
            double d = f5;
            float fCos = (((float) Math.cos(d)) * fR) + c9382yv1.a;
            float fSin = (((float) Math.sin(d)) * fR) + c9382yv1.b;
            if (i == 0) {
                path.moveTo(fCos, fSin);
            } else {
                path.lineTo(fCos, fSin);
            }
        }
        path.close();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x011f  */
    /* JADX WARN: Code duplicated, block: B:40:0x012b  */
    /* JADX WARN: Code duplicated, block: B:41:0x012f  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x01da  */
    /* JADX WARN: Code duplicated, block: B:52:0x01de  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x028b  */
    /* JADX WARN: Code duplicated, block: B:62:0x028e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0291  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:67:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x0316  */
    /* JADX WARN: Code duplicated, block: B:75:0x0331  */
    /* JADX WARN: Code duplicated, block: B:76:0x0335  */
    /* JADX WARN: Code duplicated, block: B:80:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:82:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:85:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:89:0x03cf  */
    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        String str;
        String str2;
        String str3;
        Paint paint;
        int iF;
        int i;
        Paint paint2;
        Shader shader;
        float f;
        float f2;
        Paint paint3;
        int i2;
        float f3;
        int i3;
        int i4;
        int i5;
        Paint paint4;
        int i6;
        float fR;
        Path path;
        int i7;
        int i8;
        float f4;
        float fAbs;
        float f5;
        float fCos;
        float fSin;
        boolean z;
        int iE;
        boolean z2;
        float f6;
        int i9;
        switch (this.e) {
            case 0:
                float f7 = c9382yv1.c;
                float f8 = c9382yv1.f;
                float fA = a(c9382yv1, c9382yv1.d() ? 1.6f : 1.0f) * 6.2831855f;
                float f9 = (1.2f * f8) + 1.0f;
                Path path2 = this.f;
                e(path2, c9382yv1, f7 * 0.6f, fA, f9, 0.0f);
                Path path3 = this.g;
                e(path3, c9382yv1, f7 * 0.4f, fA * 1.31f, f9 * 0.8f, 2.1f);
                Paint paint5 = c9650zv1.a;
                paint5.setShader(null);
                float f10 = 34;
                paint5.setColor(T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * ((f10 * f8) + 30))));
                canvas.drawCircle(c9382yv1.a, c9382yv1.b, AbstractC6494o8.r(f8, 0.1f, 0.72f, c9382yv1.c), paint5);
                Paint paint6 = c9650zv1.b;
                paint6.setShader(null);
                paint6.setStrokeWidth(f7 * 0.03f);
                float f11 = 70;
                paint6.setColor(T93.e(-45096, (int) (c9382yv1.c() * f11)));
                canvas.save();
                float f12 = -f7;
                canvas.translate(f12 * 0.016f, f7 * 0.008f);
                canvas.drawPath(path2, paint6);
                canvas.restore();
                paint6.setColor(T93.e(-11536897, (int) (c9382yv1.c() * f11)));
                canvas.save();
                canvas.translate(0.016f * f7, f12 * 0.008f);
                canvas.drawPath(path2, paint6);
                canvas.restore();
                int iG = (c9382yv1.g(c9382yv1.k) ^ (c9382yv1.f(c9382yv1.l) * 31)) ^ ((int) c9382yv1.c);
                if (iG != this.i || c9382yv1.a != this.j || c9382yv1.b != this.k) {
                    this.i = iG;
                    this.j = c9382yv1.a;
                    this.k = c9382yv1.b;
                    float f13 = c9382yv1.a;
                    float f14 = c9382yv1.c;
                    this.h = new RadialGradient(f13 - (0.18f * f14), c9382yv1.b - (0.22f * f14), f14 * 0.95f, new int[]{T93.e(O93.c(0.45f, c9382yv1.f(c9382yv1.l), -1), 235), T93.e(c9382yv1.g(c9382yv1.k), 220), T93.e(-15721933, 245)}, new float[]{0.0f, 0.42f, 1.0f}, Shader.TileMode.CLAMP);
                }
                paint5.setShader(this.h);
                canvas.drawPath(path2, paint5);
                paint5.setShader(null);
                paint6.setShader(null);
                float f15 = 60;
                paint6.setColor(T93.e(c9382yv1.f(c9382yv1.l), (int) (c9382yv1.c() * f15)));
                paint6.setStrokeWidth(0.055f * f7);
                canvas.drawPath(path2, paint6);
                paint6.setColor(T93.e(O93.c(0.5f, c9382yv1.f(c9382yv1.l), -1), (int) (c9382yv1.c() * 225)));
                paint6.setStrokeWidth(0.014f * f7);
                canvas.drawPath(path2, paint6);
                paint6.setColor(T93.e(-1, (int) (c9382yv1.c() * ((46 * f8) + f10))));
                paint6.setStrokeWidth(f7 * 0.01f);
                canvas.drawPath(path3, paint6);
                paint5.setShader(null);
                paint5.setColor(T93.e(-1, (int) (c9382yv1.c() * 150)));
                canvas.drawCircle(c9382yv1.a - (((((float) Math.cos(fA)) * 0.02f) + 0.2f) * f7), c9382yv1.b - (((((float) Math.sin(fA * 1.3f)) * 0.02f) + 0.24f) * f7), 0.045f * f7, paint5);
                paint5.setColor(T93.e(-1, (int) (c9382yv1.c() * f15)));
                canvas.drawCircle(c9382yv1.a - (0.2f * f7), c9382yv1.b - (0.24f * f7), f7 * 0.085f, paint5);
                L93.c(canvas, c9382yv1, c9650zv1, (f7 * 0.86f) + c9382yv1.b);
                break;
            default:
                float f16 = c9382yv1.c;
                float f17 = c9382yv1.f;
                float fA2 = a(c9382yv1, c9382yv1.d() ? 1.5f : 1.0f);
                int i10 = AbstractC9316yf3.i((int) (f17 * 6.0f), 0, 6);
                if (i10 != this.i || c9382yv1.a != this.j || c9382yv1.b != this.k) {
                    this.i = i10;
                    this.j = c9382yv1.a;
                    this.k = c9382yv1.b;
                    this.h = new RadialGradient(c9382yv1.a, c9382yv1.b, (((i10 / 6.0f) * 0.12f) + 0.5f) * c9382yv1.c, new int[]{T93.e(-1, 120), T93.e(c9382yv1.f(c9382yv1.l), 90), T93.e(c9382yv1.g(c9382yv1.k), 40), 0}, new float[]{0.0f, 0.3f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
                }
                Paint paint7 = c9650zv1.a;
                paint7.setShader(this.h);
                canvas.drawCircle(c9382yv1.a, c9382yv1.b, c9382yv1.c * 0.62f, paint7);
                paint7.setShader(null);
                float f18 = c9382yv1.c * 0.9f;
                Path path4 = this.f;
                path4.reset();
                RectF rectF = c9650zv1.j;
                float f19 = c9382yv1.a;
                float f20 = c9382yv1.b;
                rectF.set(f19 - f18, f20 - f18, f19 + f18, f20 + f18);
                path4.addArc(rectF, 0.0f, 360.0f);
                boolean z3 = c9382yv1.g;
                Paint paint8 = c9650zv1.g;
                if (!z3) {
                    EnumC5004ia1 enumC5004ia1 = c9382yv1.h;
                    EnumC5004ia1 enumC5004ia2 = EnumC5004ia1.Q;
                    Paint paint9 = c9650zv1.h;
                    if (enumC5004ia1 == enumC5004ia2) {
                        str2 = "सुन रही हूँ  •  सुन रही हूँ  •  ";
                    } else if (c9382yv1.d()) {
                        str = "SPEAKING  •  ONLINE  •  SPEAKING  •  ONLINE  •  ";
                    } else if (c9382yv1.h == EnumC5004ia1.S) {
                        str = "RECONNECT  •  RECONNECT  •  ";
                    } else if (c9382yv1.b()) {
                        str2 = "मैं यहाँ हूँ  •  मैं यहाँ हूँ  •  ";
                    } else {
                        str = "STANDBY  •  ONLINE  •  STANDBY  •  ONLINE  •  ";
                    }
                    str3 = str2;
                    paint = paint9;
                    paint.setTextSize(c9382yv1.c * (c9382yv1.p ? 0.085f : 0.105f));
                    if (c9382yv1.g) {
                        iF = -42386;
                    } else {
                        iF = c9382yv1.f(c9382yv1.l);
                    }
                    paint.setColor(T93.e(iF, (int) (185 * c9382yv1.c())));
                    canvas.save();
                    canvas.rotate(fA2 * 360.0f, c9382yv1.a, c9382yv1.b);
                    canvas.drawTextOnPath(str3, path4, 0.0f, 0.0f, paint);
                    canvas.restore();
                    paint2 = c9650zv1.b;
                    shader = null;
                    paint2.setShader(null);
                    f = 46;
                    paint2.setColor(T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * f)));
                    paint2.setStrokeWidth(c9382yv1.c * 0.006f);
                    canvas.drawCircle(c9382yv1.a, c9382yv1.b, (c9382yv1.c * 0.075f) + f18, paint2);
                    f2 = c9382yv1.c * 0.76f;
                    canvas.save();
                    canvas.rotate((-fA2) * 360.0f * 0.55f, c9382yv1.a, c9382yv1.b);
                    paint3 = c9650zv1.d;
                    paint3.setShader(null);
                    paint3.setStrokeWidth(c9382yv1.c * 0.01f);
                    i2 = 0;
                    for (i = 60; i2 < i; i = 60) {
                        float f21 = (i2 * 6.2831855f) / 60.0f;
                        if (i2 % 5 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float f22 = c9382yv1.c;
                        if (z2) {
                            f6 = 0.052f;
                        } else {
                            f6 = 0.026f;
                        }
                        float f23 = f2 - (f22 * f6);
                        int iG2 = c9382yv1.g(c9382yv1.k);
                        if (z2) {
                            i9 = 170;
                        } else {
                            i9 = 60;
                        }
                        paint3.setColor(T93.e(iG2, (int) (i9 * c9382yv1.c())));
                        double d = f21;
                        Paint paint10 = paint3;
                        canvas.drawLine((((float) Math.cos(d)) * f23) + c9382yv1.a, c9382yv1.b + (((float) Math.sin(d)) * f23), c9382yv1.a + (((float) Math.cos(d)) * f2), c9382yv1.b + (((float) Math.sin(d)) * f2), paint10);
                        i2++;
                        shader = null;
                        paint3 = paint10;
                        f = f;
                        f2 = f2;
                        paint2 = paint2;
                    }
                    f3 = f;
                    Shader shader2 = shader;
                    Paint paint11 = paint2;
                    canvas.restore();
                    float f24 = c9382yv1.c * 0.62f;
                    float f25 = 36;
                    i4 = (int) (f25 * f17);
                    i5 = ((int) ((fA2 * f25) * 2.0f)) % 36;
                    float f26 = c9382yv1.a;
                    float f27 = c9382yv1.b;
                    rectF.set(f26 - f24, f27 - f24, f26 + f24, f27 + f24);
                    paint4 = c9650zv1.c;
                    paint4.setShader(shader2);
                    paint4.setStrokeWidth(c9382yv1.c * 0.038f);
                    i6 = 0;
                    for (i3 = 36; i6 < i3; i3 = 36) {
                        if (i6 < i4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i6 == i5) {
                            iE = T93.e(-1, (int) (c9382yv1.c() * 220));
                        } else if (z) {
                            iE = T93.e(O93.c(0.35f, c9382yv1.f(c9382yv1.l), -1), (int) (c9382yv1.c() * 235));
                        } else {
                            iE = T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * f3));
                        }
                        paint4.setColor(iE);
                        Paint paint12 = paint4;
                        canvas.drawArc(rectF, ((i6 * 10.0f) - 90.0f) + 1.5f, 7.0f, false, paint12);
                        i6++;
                        paint4 = paint12;
                        i5 = i5;
                    }
                    fR = AbstractC6494o8.r(f17, 0.03f, 0.46f, c9382yv1.c);
                    path = this.g;
                    path.reset();
                    for (i7 = 0; i7 < 6; i7++) {
                        double d2 = ((i7 * 6.2831855f) / 6.0f) - 0.5235988f;
                        fCos = (((float) Math.cos(d2)) * fR) + c9382yv1.a;
                        fSin = (((float) Math.sin(d2)) * fR) + c9382yv1.b;
                        if (i7 == 0) {
                            path.moveTo(fCos, fSin);
                        } else {
                            path.lineTo(fCos, fSin);
                        }
                    }
                    path.close();
                    canvas.save();
                    canvas.rotate(fA2 * 60.0f, c9382yv1.a, c9382yv1.b);
                    paint11.setShader(shader2);
                    paint11.setColor(T93.e(c9382yv1.f(c9382yv1.l), (int) (c9382yv1.c() * 44)));
                    paint11.setStrokeWidth(c9382yv1.c * 0.034f);
                    canvas.drawPath(path, paint11);
                    paint11.setColor(T93.e(O93.c(0.6f, c9382yv1.f(c9382yv1.l), -1), (int) (c9382yv1.c() * 225)));
                    paint11.setStrokeWidth(c9382yv1.c * 0.01f);
                    canvas.drawPath(path, paint11);
                    paint7.setShader(shader2);
                    for (i8 = 0; i8 < 6; i8++) {
                        float f28 = i8;
                        float f29 = ((f28 * 6.2831855f) / 6.0f) - 0.5235988f;
                        float f30 = fA2 * 3.0f;
                        f4 = f30 - ((int) f30);
                        if (f4 < 0.0f) {
                            f4 += 1.0f;
                        }
                        fAbs = Math.abs(f4 - (f28 / 6.0f));
                        if (fAbs > 0.5f) {
                            fAbs = 1.0f - fAbs;
                        }
                        if (fAbs >= 0.1f) {
                            f5 = 0.0f;
                        } else {
                            f5 = 1.0f - (fAbs / 0.1f);
                        }
                        float f31 = (f5 * 0.55f) + 0.45f;
                        double d3 = f29;
                        c9650zv1.b(canvas, c9382yv1.a + (((float) Math.cos(d3)) * fR), (((float) Math.sin(d3)) * fR) + c9382yv1.b, c9382yv1.c * 0.014f * f31, -1, c9382yv1.c() * f31);
                    }
                    canvas.restore();
                    L93.b(canvas, c9382yv1, c9650zv1, f16 * 0.74f);
                } else {
                    str = "MIC OFF  •  MIC OFF  •  MIC OFF  •  ";
                }
                paint = paint8;
                str3 = str;
                paint.setTextSize(c9382yv1.c * (c9382yv1.p ? 0.085f : 0.105f));
                if (c9382yv1.g) {
                    iF = -42386;
                } else {
                    iF = c9382yv1.f(c9382yv1.l);
                }
                paint.setColor(T93.e(iF, (int) (185 * c9382yv1.c())));
                canvas.save();
                canvas.rotate(fA2 * 360.0f, c9382yv1.a, c9382yv1.b);
                canvas.drawTextOnPath(str3, path4, 0.0f, 0.0f, paint);
                canvas.restore();
                paint2 = c9650zv1.b;
                shader = null;
                paint2.setShader(null);
                f = 46;
                paint2.setColor(T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * f)));
                paint2.setStrokeWidth(c9382yv1.c * 0.006f);
                canvas.drawCircle(c9382yv1.a, c9382yv1.b, (c9382yv1.c * 0.075f) + f18, paint2);
                f2 = c9382yv1.c * 0.76f;
                canvas.save();
                canvas.rotate((-fA2) * 360.0f * 0.55f, c9382yv1.a, c9382yv1.b);
                paint3 = c9650zv1.d;
                paint3.setShader(null);
                paint3.setStrokeWidth(c9382yv1.c * 0.01f);
                i2 = 0;
                while (i2 < i) {
                    float f210 = (i2 * 6.2831855f) / 60.0f;
                    if (i2 % 5 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    float f211 = c9382yv1.c;
                    if (z2) {
                        f6 = 0.052f;
                    } else {
                        f6 = 0.026f;
                    }
                    float f212 = f2 - (f211 * f6);
                    int iG3 = c9382yv1.g(c9382yv1.k);
                    if (z2) {
                        i9 = 170;
                    } else {
                        i9 = 60;
                    }
                    paint3.setColor(T93.e(iG3, (int) (i9 * c9382yv1.c())));
                    double d4 = f210;
                    Paint paint13 = paint3;
                    canvas.drawLine((((float) Math.cos(d4)) * f212) + c9382yv1.a, c9382yv1.b + (((float) Math.sin(d4)) * f212), c9382yv1.a + (((float) Math.cos(d4)) * f2), c9382yv1.b + (((float) Math.sin(d4)) * f2), paint13);
                    i2++;
                    shader = null;
                    paint3 = paint13;
                    f = f;
                    f2 = f2;
                    paint2 = paint2;
                }
                f3 = f;
                Shader shader3 = shader;
                Paint paint14 = paint2;
                canvas.restore();
                float f213 = c9382yv1.c * 0.62f;
                float f214 = 36;
                i4 = (int) (f214 * f17);
                i5 = ((int) ((fA2 * f214) * 2.0f)) % 36;
                float f215 = c9382yv1.a;
                float f216 = c9382yv1.b;
                rectF.set(f215 - f213, f216 - f213, f215 + f213, f216 + f213);
                paint4 = c9650zv1.c;
                paint4.setShader(shader3);
                paint4.setStrokeWidth(c9382yv1.c * 0.038f);
                i6 = 0;
                while (i6 < i3) {
                    if (i6 < i4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i6 == i5) {
                        iE = T93.e(-1, (int) (c9382yv1.c() * 220));
                    } else if (z) {
                        iE = T93.e(O93.c(0.35f, c9382yv1.f(c9382yv1.l), -1), (int) (c9382yv1.c() * 235));
                    } else {
                        iE = T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * f3));
                    }
                    paint4.setColor(iE);
                    Paint paint15 = paint4;
                    canvas.drawArc(rectF, ((i6 * 10.0f) - 90.0f) + 1.5f, 7.0f, false, paint15);
                    i6++;
                    paint4 = paint15;
                    i5 = i5;
                }
                fR = AbstractC6494o8.r(f17, 0.03f, 0.46f, c9382yv1.c);
                path = this.g;
                path.reset();
                while (i7 < 6) {
                    double d5 = ((i7 * 6.2831855f) / 6.0f) - 0.5235988f;
                    fCos = (((float) Math.cos(d5)) * fR) + c9382yv1.a;
                    fSin = (((float) Math.sin(d5)) * fR) + c9382yv1.b;
                    if (i7 == 0) {
                        path.moveTo(fCos, fSin);
                    } else {
                        path.lineTo(fCos, fSin);
                    }
                }
                path.close();
                canvas.save();
                canvas.rotate(fA2 * 60.0f, c9382yv1.a, c9382yv1.b);
                paint14.setShader(shader3);
                paint14.setColor(T93.e(c9382yv1.f(c9382yv1.l), (int) (c9382yv1.c() * 44)));
                paint14.setStrokeWidth(c9382yv1.c * 0.034f);
                canvas.drawPath(path, paint14);
                paint14.setColor(T93.e(O93.c(0.6f, c9382yv1.f(c9382yv1.l), -1), (int) (c9382yv1.c() * 225)));
                paint14.setStrokeWidth(c9382yv1.c * 0.01f);
                canvas.drawPath(path, paint14);
                paint7.setShader(shader3);
                while (i8 < 6) {
                    float f217 = i8;
                    float f218 = ((f217 * 6.2831855f) / 6.0f) - 0.5235988f;
                    float f32 = fA2 * 3.0f;
                    f4 = f32 - ((int) f32);
                    if (f4 < 0.0f) {
                        f4 += 1.0f;
                    }
                    fAbs = Math.abs(f4 - (f217 / 6.0f));
                    if (fAbs > 0.5f) {
                        fAbs = 1.0f - fAbs;
                    }
                    if (fAbs >= 0.1f) {
                        f5 = 0.0f;
                    } else {
                        f5 = 1.0f - (fAbs / 0.1f);
                    }
                    float f33 = (f5 * 0.55f) + 0.45f;
                    double d6 = f218;
                    c9650zv1.b(canvas, c9382yv1.a + (((float) Math.cos(d6)) * fR), (((float) Math.sin(d6)) * fR) + c9382yv1.b, c9382yv1.c * 0.014f * f33, -1, c9382yv1.c() * f33);
                }
                canvas.restore();
                L93.b(canvas, c9382yv1, c9650zv1, f16 * 0.74f);
                break;
        }
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void d(float f) {
        switch (this.e) {
            case 0:
                this.i = -1;
                break;
            default:
                this.i = -1;
                break;
        }
    }
}
