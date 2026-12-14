package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;

/* JADX INFO: renamed from: gp1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4537gp1 extends AbstractC0296Cv1 {
    public static final float[] p = {-72.0f, -18.0f, 34.0f, 96.0f, 148.0f, 206.0f, 262.0f, 312.0f};
    public static final float[] q = {0.93f, 0.72f, 0.9f, 0.75f, 0.93f, 0.73f, 0.89f, 0.77f};
    public static final float[] r = {0.9f, 0.7f, 0.88f, 0.74f, 0.9f, 0.72f, 0.86f, 0.76f};
    public static final float[] s = {-0.46f, 0.1f, 0.09f, -0.09f, -0.17f, 0.06f, 0.07f, -0.05f, 0.07f, 0.07f, 0.06f, 0.06f, 0.38f, 0.11f, 0.08f, 0.1f};
    public float e;
    public float f;
    public float g;
    public int h;
    public int i;
    public boolean j;
    public RadialGradient k;
    public RadialGradient l;
    public SweepGradient m;
    public RadialGradient n;
    public int o;

    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        float fSin;
        float f;
        float f2;
        float f3;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        C9382yv1 c9382yv2 = c9382yv1;
        boolean z2 = c9382yv2.p;
        float f4 = c9382yv2.d;
        float f5 = f4 * 6.2831855f;
        float f6 = f4 * 360.0f;
        float f7 = c9382yv2.f;
        if (z2) {
            fSin = c9382yv1.b() ? (0.09f * f7) + 1.0f : 0.985f + (((((float) Math.sin(2.6f * f5)) * 0.5f) + 0.5f) * 0.03f);
        } else {
            fSin = (f7 * 0.05f) + (((float) Math.sin(f5 * 2.4f)) * 0.03f) + 0.97f;
        }
        float f8 = c9382yv2.c;
        float f9 = (z2 ? 1.0f : 0.94f) * f8 * fSin;
        if (f8 != this.e || c9382yv2.a != this.f || c9382yv2.b != this.g || c9382yv2.g(c9382yv2.k) != this.h || c9382yv2.f(c9382yv2.l) != this.i || c9382yv2.p != this.j) {
            this.e = c9382yv2.c;
            this.f = c9382yv2.a;
            this.g = c9382yv2.b;
            this.h = c9382yv2.g(c9382yv2.k);
            this.i = c9382yv2.f(c9382yv2.l);
            boolean z3 = c9382yv2.p;
            this.j = z3;
            float f10 = c9382yv2.c;
            float f11 = z3 ? 0.6f : 0.62f;
            float f12 = c9382yv2.a - (0.18f * f10);
            float f13 = c9382yv2.b - (0.22f * f10);
            float f14 = f10 * f11;
            float f15 = f14 * 1.9f;
            int[] iArr = z3 ? new int[]{-15064265, -15656921, -16052192} : new int[]{-15853000, -16315364, -16579316};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.k = new RadialGradient(f12, f13, f15, iArr, new float[]{0.0f, 0.55f, 1.0f}, tileMode);
            this.l = new RadialGradient(c9382yv2.a, c9382yv2.b, f14, new int[]{0, T93.e(c9382yv2.g(c9382yv2.k), z3 ? 41 : 44)}, new float[]{0.0f, 1.0f}, tileMode);
            this.m = new SweepGradient(c9382yv2.a, c9382yv2.b, new int[]{T93.e(c9382yv2.f(c9382yv2.l), 217), T93.e(-1, 140), T93.e(c9382yv2.g(c9382yv2.k), 217), T93.e(c9382yv2.f(c9382yv2.l), 64), T93.e(c9382yv2.f(c9382yv2.l), 217)}, (float[]) null);
            this.o = -1;
        }
        float f16 = z2 ? 0.82f : 0.9f;
        float f17 = z2 ? 0.72f : 0.8f;
        float f18 = z2 ? 0.61f : 0.63f;
        float f19 = z2 ? 0.6f : 0.62f;
        int i6 = AbstractC9316yf3.i((int) (f7 * 8.0f), 0, 8);
        if (i6 != this.o) {
            this.o = i6;
            this.n = new RadialGradient(c9382yv2.a, c9382yv2.b, c9382yv2.c, new int[]{T93.e(c9382yv2.g(c9382yv2.k), (int) (((i6 / 8.0f) * 40) + 54)), T93.e(c9382yv2.f(c9382yv2.l), 26), 0}, new float[]{0.0f, 0.62f, 1.0f}, Shader.TileMode.CLAMP);
        }
        Paint paint = c9650zv1.a;
        paint.setShader(this.n);
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, c9382yv2.c, paint);
        paint.setShader(null);
        Paint paint2 = c9650zv1.d;
        if (z2) {
            paint2.setShader(null);
            paint2.setStrokeWidth(1.6f);
            paint.setShader(null);
            int iE = AbstractC3157bf3.e(0, 15, 4);
            if (iE >= 0) {
                int i7 = 0;
                while (true) {
                    float[] fArr = s;
                    float f20 = fArr[i7];
                    float f21 = fArr[i7 + 1];
                    float f22 = fArr[i7 + 2];
                    float f23 = fArr[i7 + 3];
                    int iE2 = AbstractC3157bf3.e(-1, 1, 2);
                    if (-1 <= iE2) {
                        int i8 = -1;
                        while (true) {
                            float f24 = (f9 * f20) + c9382yv2.b;
                            i5 = iE;
                            f = f7;
                            float fE = AbstractC9316yf3.e(((float) Math.sqrt(AbstractC9316yf3.b((f16 * f16) - (f20 * f20), 0.0f))) + 0.02f, 0.93f);
                            float fE2 = AbstractC9316yf3.e(fE + f21, 0.96000004f);
                            float f25 = f6;
                            float fE3 = AbstractC9316yf3.e(fE2 + f22, 0.99f);
                            float f26 = c9382yv2.a;
                            z = z2;
                            float f27 = i8 * f9;
                            float f28 = (fE * f27) + f26;
                            float f29 = (fE2 * f27) + f26;
                            float f30 = (f27 * fE3) + f26;
                            float f31 = (f9 * f23) + f24;
                            int i9 = i7 / 4;
                            int iE3 = T93.e(i9 % 2 == 0 ? c9382yv2.g(c9382yv2.k) : c9382yv2.f(c9382yv2.l), (int) (77 * c9382yv1.c()));
                            paint2.setColor(iE3);
                            i3 = i7;
                            i2 = 0;
                            f3 = f16;
                            i = 40;
                            f2 = f25;
                            canvas.drawLine(f28, f24, f29, f24, paint2);
                            canvas.drawLine(f29, f24, f29, f31, paint2);
                            canvas.drawLine(f29, f31, f30, f31, paint2);
                            paint.setColor(T93.e(iE3, (int) (c9382yv1.c() * 140)));
                            canvas.drawCircle(f30, f31, f9 * 0.012f, paint);
                            float f32 = (i9 * 0.23f) + (c9382yv2.d * 2.5f);
                            float f33 = f32 - ((int) f32);
                            if (f33 < 0.0f) {
                                f33 += 1.0f;
                            }
                            paint.setColor(T93.e(-1, (int) (c9382yv1.c() * (1.0f - f33) * 230)));
                            canvas.drawCircle(((f29 - f28) * f33) + f28, f24, 0.011f * f9, paint);
                            if (i8 == iE2) {
                                break;
                            }
                            i8 += 2;
                            i7 = i3;
                            f7 = f;
                            z2 = z;
                            f16 = f3;
                            iE = i5;
                            f6 = f2;
                        }
                        i4 = i5;
                    } else {
                        i3 = i7;
                        f = f7;
                        f2 = f6;
                        f3 = f16;
                        z = z2;
                        i = 40;
                        i2 = 0;
                        i4 = iE;
                    }
                    if (i3 == i4) {
                        break;
                    }
                    iE = i4;
                    f7 = f;
                    z2 = z;
                    f16 = f3;
                    f6 = f2;
                    i7 = i3 + 4;
                }
            } else {
                i2 = 0;
                f = f7;
                f2 = f6;
                f3 = f16;
                z = z2;
                i = 40;
            }
        } else {
            f = f7;
            f2 = f6;
            f3 = f16;
            z = z2;
            i = 40;
            i2 = 0;
        }
        boolean z4 = c9382yv2.p;
        Paint paint3 = c9650zv1.b;
        paint3.setShader(null);
        paint3.setColor(T93.e(c9382yv2.g(c9382yv2.k), (int) (c9382yv1.c() * (z4 ? 41 : i))));
        float f34 = 0.008f * f9;
        paint3.setStrokeWidth(f34);
        float f35 = f9 * f3;
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f35, paint3);
        paint2.setShader(null);
        paint2.setStrokeWidth(f34);
        int i10 = z4 ? 72 : 60;
        float f36 = 360.0f / i10;
        int i11 = z4 ? 6 : 5;
        int i12 = i2;
        while (true) {
            float f37 = 0.018f;
            if (i12 >= i10) {
                break;
            }
            float radians = (float) Math.toRadians(i12 * f36);
            int i13 = i12 % i11 == 0 ? 1 : i2;
            if (i13 != 0) {
                f37 = z4 ? 0.035f : 0.05f;
            } else if (!z4) {
                f37 = 0.026f;
            }
            float f38 = (f3 - f37) * f9;
            paint2.setColor(T93.e(c9382yv2.g(c9382yv2.k), (int) (c9382yv1.c() * (i13 != 0 ? 76 : 34))));
            double d = radians;
            canvas.drawLine(c9382yv2.a + (((float) Math.cos(d)) * f38), (((float) Math.sin(d)) * f38) + c9382yv2.b, (((float) Math.cos(d)) * f35) + c9382yv2.a, (((float) Math.sin(d)) * f35) + c9382yv2.b, paint2);
            i12++;
            i10 = i10;
        }
        paint3.setShader(null);
        paint3.setColor(T93.e(-1, 16));
        paint3.setStrokeWidth(0.075f * f9);
        float f39 = f9 * f17;
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f39, paint3);
        float f40 = 56;
        paint3.setColor(T93.e(c9382yv2.g(c9382yv2.k), (int) (c9382yv1.c() * f40)));
        paint3.setStrokeWidth(0.009f * f9);
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f39, paint3);
        float f41 = (c9382yv2.p ? 0.045f : 0.055f) * f9;
        float f42 = f2;
        float f43 = (-f42) * 0.7f;
        float fC = c9382yv1.c();
        boolean z5 = z;
        c9650zv1.a(canvas, c9382yv2.a, c9382yv2.b, f39, f42 + 150.0f, 78.0f, -1, f41 * 1.15f, fC);
        c9650zv1.a(canvas, c9382yv2.a, c9382yv2.b, f39, f42 - 20.0f, 62.0f, c9382yv2.f(c9382yv2.l), f41, fC);
        float f44 = 0.65f;
        c9650zv1.a(canvas, c9382yv2.a, c9382yv2.b, (f17 - 0.11f) * f9, f43 + 40.0f, 46.0f, c9382yv2.g(c9382yv2.k), f41 * 0.65f, fC * 0.9f);
        c9650zv1.a(canvas, c9382yv2.a, c9382yv2.b, f35, f43 + 220.0f, 26.0f, c9382yv2.f(c9382yv2.l), f41 * 0.5f, fC * 0.8f);
        paint.setShader(this.k);
        float f45 = f9 * f19;
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f45, paint);
        paint.setShader(this.l);
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f45, paint);
        paint.setShader(null);
        canvas.save();
        canvas.rotate(f42 * 0.5f, c9382yv2.a, c9382yv2.b);
        paint3.setShader(this.m);
        paint3.setStrokeWidth(f9 * (c9382yv2.p ? 0.012f : 0.018f));
        float f46 = f9 * f18;
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f46, paint3);
        paint3.setShader(null);
        canvas.restore();
        paint3.setColor(T93.e(c9382yv2.g(c9382yv2.k), (int) (c9382yv1.c() * ((f * f40) + 26))));
        paint3.setStrokeWidth(f9 * (c9382yv2.p ? 0.05f : 0.07f));
        canvas.drawCircle(c9382yv2.a, c9382yv2.b, f46, paint3);
        float[] fArr2 = z5 ? r : q;
        paint2.setShader(null);
        paint.setShader(null);
        int i14 = i2;
        while (i14 < 8) {
            float radians2 = (float) Math.toRadians(p[i14]);
            float f47 = fArr2[i14] * f9;
            float fAbs = (Math.abs((float) Math.sin((i14 * 1.7f) + f5)) * f44) + 0.35f;
            Paint paint4 = paint;
            double d2 = radians2;
            float fCos = (((float) Math.cos(d2)) * f47) + c9382yv2.a;
            c9382yv2 = c9382yv1;
            float fSin2 = (((float) Math.sin(d2)) * f47) + c9382yv2.b;
            float f48 = f9 * 0.035f * fAbs;
            int iF = i14 % 3 == 0 ? c9382yv2.f(c9382yv2.l) : -1;
            int iC = (int) (c9382yv1.c() * 230 * fAbs);
            paint4.setColor(T93.e(iF, (int) (iC * 0.35f)));
            canvas.drawCircle(fCos, fSin2, f48 * 0.9f, paint4);
            paint2.setColor(T93.e(iF, iC));
            paint2.setStrokeWidth(0.42f * f48);
            float f49 = f48 * 2.4f;
            canvas.drawLine(fCos - f49, fSin2, fCos + f49, fSin2, paint2);
            canvas.drawLine(fCos, fSin2 - f49, fCos, fSin2 + f49, paint2);
            i14++;
            paint = paint4;
            f44 = 0.65f;
        }
        L93.b(canvas, c9382yv2, c9650zv1, f45 * 2.0f * 0.8f);
    }
}
