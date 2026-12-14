package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: renamed from: tY0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7940tY0 extends AbstractC0296Cv1 {
    public static final float[] q = {0.94f, 0.82f, 0.7f};
    public static final float[] r = {18.0f, -34.0f, 62.0f};
    public static final float[] s = {0.3f, 2.1f, 4.0f};
    public static final float[] t = {20.0f, 140.0f, 260.0f};
    public static final float[] u = {214.0f, 168.0f, 122.0f};
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[][] i;
    public final int[] j;
    public final float[] k;
    public float l;
    public RadialGradient m;
    public int n;
    public float o;
    public float p;

    public C7940tY0() {
        super(EnumC0400Dv1.MAYA_2047);
        this.e = new float[780];
        this.f = new float[1040];
        this.g = new float[1040];
        this.h = new float[450];
        float[][] fArr = new float[3][];
        for (int i = 0; i < 3; i++) {
            fArr[i] = new float[300];
        }
        this.i = fArr;
        this.j = new int[3];
        this.k = new float[3];
        this.n = -1;
        this.o = Float.NaN;
        this.p = Float.NaN;
        for (int i2 = 0; i2 < 260; i2++) {
            float f = (i2 / 260.0f) * 6.2831855f;
            float f2 = 7.0f * f;
            int i3 = i2 * 3;
            double dSin = ((float) Math.sin(f)) * 1.15f;
            double d = f2;
            this.e[i3] = ((float) Math.cos(dSin)) * ((float) Math.cos(d));
            this.e[i3 + 1] = (float) Math.sin(dSin);
            this.e[i3 + 2] = ((float) Math.cos(dSin)) * ((float) Math.sin(d));
        }
        Q93.b(this.h, 150);
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        float f;
        float[] fArr;
        float[][] fArr2;
        float f2;
        float[] fArr3;
        float[] fArr4;
        float f3;
        float f4;
        C7940tY0 c7940tY0 = this;
        float f5 = c9382yv1.f;
        if (c9382yv1.d()) {
            f = 1.5f;
        } else {
            f = c9382yv1.e() ? 1.2f : 0.85f;
        }
        float fA = c7940tY0.a(c9382yv1, f);
        float fSin = (((float) Math.sin(fA * 6.2831855f)) * 0.035f) + fA;
        float f6 = fSin * 6.2831855f;
        double d = f6;
        float fSin2 = (float) Math.sin(d);
        float fCos = (float) Math.cos(d);
        double dSin = ((float) Math.sin(0.41f * f6)) * 0.42f;
        float f7 = fCos;
        float fSin3 = (float) Math.sin(dSin);
        float fCos2 = (float) Math.cos(dSin);
        int i = AbstractC9316yf3.i((int) (f5 * 6.0f), 0, 6);
        float f8 = 0.0f;
        int i2 = 150;
        if (i != c7940tY0.n || c9382yv1.a != c7940tY0.o || c9382yv1.b != c7940tY0.p) {
            c7940tY0.n = i;
            c7940tY0.o = c9382yv1.a;
            c7940tY0.p = c9382yv1.b;
            float f9 = c9382yv1.a;
            float f10 = c7940tY0.l;
            c7940tY0.m = new RadialGradient(f9 - (0.16f * f10), c9382yv1.b - (f10 * 0.2f), (((i / 6.0f) * 0.3f) + 1.05f) * f10, new int[]{T93.e(c9382yv1.a(-1378561), 150), T93.e(c9382yv1.f(-14030873), 96), T93.e(c9382yv1.g(-9675545), 52), 0}, new float[]{0.0f, 0.26f, 0.58f, 1.0f}, Shader.TileMode.CLAMP);
        }
        Paint paint = c9650zv1.a;
        paint.setShader(c7940tY0.m);
        canvas.drawCircle(c9382yv1.a, c9382yv1.b, c9382yv1.c * 0.98f, paint);
        paint.setShader(null);
        int[] iArr = c7940tY0.j;
        AbstractC0450Ei.s(0, iArr);
        int i3 = 0;
        while (true) {
            fArr = c7940tY0.k;
            fArr2 = c7940tY0.i;
            if (i3 >= i2) {
                break;
            }
            int i4 = i3 * 3;
            float fSin4 = (f5 * 0.2f * ((float) Math.sin((1.6f * f6) + (Q93.c(i3, 13) * 6.2831855f)))) + (Q93.c(i3, 29) * 0.42f) + 1.1f;
            float[] fArr5 = c7940tY0.h;
            float f11 = fCos2;
            int i5 = AbstractC9316yf3.i((int) ((Q93.d(fArr5[i4], fArr5[i4 + 1], fArr5[i4 + 2], fSin2, f7, fSin3, fCos2, c7940tY0.k) + 1.0f) * 0.5f * 3.0f), 0, 2);
            float[] fArr6 = fArr2[i5];
            int i6 = iArr[i5];
            float f12 = fSin3;
            float f13 = c9382yv1.a;
            float f14 = fArr[0];
            float f15 = c7940tY0.l;
            fArr6[i6] = (f14 * f15 * fSin4) + f13;
            fArr6[i6 + 1] = (fArr[1] * f15 * fSin4) + c9382yv1.b;
            iArr[i5] = i6 + 2;
            i3++;
            fCos2 = f11;
            fSin3 = f12;
            i2 = 150;
        }
        float f16 = fCos2;
        float f17 = fSin3;
        float f18 = 0.42f;
        Paint paint2 = c9650zv1.e;
        paint2.setShader(null);
        int i7 = 0;
        while (i7 < 3) {
            int i8 = iArr[i7];
            if (i8 != 0) {
                float f19 = i7 / 2.0f;
                paint2.setColor(T93.e(i7 == 2 ? c9382yv1.f(-14030873) : c9382yv1.g(-9675545), (int) (c9382yv1.c() * ((130 * f19) + 40))));
                paint2.setStrokeWidth(((f5 * 0.3f) + 1.0f) * AbstractC6494o8.r(f19, 0.01f, 0.005f, c9382yv1.c));
                canvas.drawPoints(fArr2[i7], 0, i8, paint2);
            }
            i7++;
            iArr = iArr;
        }
        int i9 = 1;
        int iG = c9382yv1.g(-9675545);
        int iF = c9382yv1.f(-14030873);
        int i10 = 0;
        while (true) {
            f2 = 0.1f;
            if (i10 >= 3) {
                break;
            }
            float f20 = i10 == i9 ? -1.0f : 1.0f;
            float f21 = q[i10] * c9382yv1.c;
            float fB = AbstractC9316yf3.b((Math.abs((float) Math.sin((((i10 * 0.1f) + 0.28f) * f6 * f20) + s[i10])) * 0.92f) + 0.08f, 0.12f);
            canvas.save();
            canvas.rotate((55.0f * fSin * f20) + r[i10], c9382yv1.a, c9382yv1.b);
            canvas.scale(1.0f, fB, c9382yv1.a, c9382yv1.b);
            RectF rectF = c9650zv1.j;
            float f22 = c9382yv1.a;
            float f23 = c9382yv1.b;
            rectF.set(f22 - f21, f23 - f21, f22 + f21, f23 + f21);
            float f24 = c9382yv1.a;
            float f25 = c9382yv1.b;
            float[] fArr7 = t;
            float f26 = fArr7[i10];
            float[] fArr8 = u;
            float f27 = fArr8[i10];
            int i11 = i10 == 0 ? iF : iG;
            int i12 = i10;
            float f28 = f18;
            c9650zv1.a(canvas, f24, f25, f21, f26, f27, i11, c9382yv1.c * 0.011f, AbstractC6494o8.r(f5, 0.3f, 0.7f, c9382yv1.c()));
            c9650zv1.a(canvas, c9382yv1.a, c9382yv1.b, f21, fArr7[i12] + 180.0f, fArr8[i12] * f28, iG, c9382yv1.c * 0.007f, c9382yv1.c() * 0.55f);
            canvas.restore();
            i10 = i12 + 1;
            f18 = f28;
            i9 = 1;
            paint = paint;
            fArr = fArr;
            fSin2 = fSin2;
            f6 = f6;
            f5 = f5;
            f7 = f7;
            f17 = f17;
        }
        float f29 = fSin2;
        float f30 = f6;
        float[] fArr9 = fArr;
        float f31 = f5;
        int i13 = i9;
        float f32 = f17;
        float f33 = f7;
        Paint paint3 = paint;
        float f34 = f18;
        float f35 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            fArr3 = c7940tY0.f;
            fArr4 = c7940tY0.g;
            if (i15 >= 260) {
                break;
            }
            int i18 = i15 * 3;
            float[] fArr10 = c7940tY0.e;
            float f36 = fArr10[i18];
            float f37 = fArr10[i18 + 1];
            float f38 = fArr10[i18 + 2];
            float f39 = (f38 * f29) + (f36 * f33);
            float f40 = (f38 * f33) + ((-f36) * f29);
            float f41 = (f37 * f16) - (f40 * f32);
            float f42 = (f40 * f16) + (f37 * f32);
            fArr9[0] = f39;
            fArr9[i13] = f41;
            if (f42 < -0.05f) {
                f4 = f34;
                f3 = f31;
                i17 = 0;
            } else {
                float f43 = (i15 / 260.0f) * 6.2831855f;
                f3 = f31;
                float fAbs = ((Math.abs((((float) Math.sin((1.4f * f30) + (f43 * 11.0f))) * 0.22f) + (((float) Math.sin((f43 * 6.0f) - (2.2f * f30))) * 0.35f)) * 0.55f) + 0.45f) * ((0.9f * f3) + f2);
                float f44 = c9382yv1.a;
                float f45 = fArr9[0];
                float f46 = c7940tY0.l;
                float f47 = (f45 * f46) + f44;
                float f48 = c9382yv1.b;
                float f49 = fArr9[i13];
                float f50 = (f49 * f46) + f48;
                f4 = 0.42f;
                float fR = AbstractC6494o8.r(fAbs, 0.42f, 1.0f, f46);
                float f51 = (f45 * fR) + f44;
                float f52 = (f49 * fR) + f48;
                fArr3[i16] = f47;
                fArr3[i16 + 1] = f50;
                int i19 = i16 + 3;
                fArr3[i16 + 2] = f51;
                i16 += 4;
                fArr3[i19] = f52;
                if (i17 != 0) {
                    fArr4[i14] = f8;
                    fArr4[i14 + 1] = f35;
                    int i20 = i14 + 3;
                    fArr4[i14 + 2] = f51;
                    i14 += 4;
                    fArr4[i20] = f52;
                }
                f8 = f51;
                i17 = i13;
                f35 = f52;
            }
            i15++;
            f31 = f3;
            f2 = 0.1f;
            f34 = f4;
            c7940tY0 = this;
        }
        float f53 = f31;
        Paint paint4 = c9650zv1.c;
        paint4.setShader(null);
        float f54 = 70;
        paint4.setColor(T93.e(c9382yv1.g(-9675545), (int) (c9382yv1.c() * ((90 * f53) + f54))));
        paint4.setStrokeWidth(AbstractC9316yf3.b(c9382yv1.c * 0.011f, 1.0f));
        if (i16 > 0) {
            canvas.drawLines(fArr3, 0, i16, paint4);
        }
        paint4.setColor(T93.e(c9382yv1.f(-14030873), (int) (c9382yv1.c() * ((100 * f53) + 150))));
        paint4.setStrokeWidth(AbstractC9316yf3.b(c9382yv1.c * 0.013f, 1.2f));
        if (i14 > 0) {
            canvas.drawLines(fArr4, 0, i14, paint4);
        }
        paint4.setColor(T93.e(-49730, (int) (c9382yv1.c() * f54)));
        paint4.setStrokeWidth(AbstractC9316yf3.b(c9382yv1.c * 0.007f, 1.0f));
        canvas.save();
        float f55 = c9382yv1.c;
        canvas.translate(f55 * 0.01f, (-f55) * 0.006f);
        if (i14 > 0) {
            canvas.drawLines(fArr4, 0, i14, paint4);
        }
        canvas.restore();
        float fR2 = AbstractC6494o8.r(f53, 0.1f, 0.3f, this.l);
        paint3.setShader(null);
        paint3.setColor(T93.e(c9382yv1.g(-15459784), (int) (c9382yv1.c() * 215)));
        canvas.drawCircle(c9382yv1.a, c9382yv1.b, fR2, paint3);
        Paint paint5 = c9650zv1.b;
        paint5.setShader(null);
        paint5.setStrokeWidth(c9382yv1.c * 0.008f);
        paint5.setColor(T93.e(-49730, (int) (c9382yv1.c() * 110)));
        canvas.drawCircle(c9382yv1.a - (c9382yv1.c * 0.006f), c9382yv1.b, fR2, paint5);
        paint5.setColor(T93.e(c9382yv1.f(-14030873), (int) (c9382yv1.c() * 130)));
        canvas.drawCircle((c9382yv1.c * 0.006f) + c9382yv1.a, c9382yv1.b, fR2, paint5);
        paint5.setColor(T93.e(c9382yv1.a(-1378561), (int) (c9382yv1.c() * ((80 * f53) + 160))));
        canvas.drawCircle(c9382yv1.a, c9382yv1.b, fR2, paint5);
        double d2 = f30 * 1.7f;
        c9650zv1.b(canvas, c9382yv1.a + (((float) Math.cos(d2)) * fR2), (((float) Math.sin(d2)) * fR2) + c9382yv1.b, AbstractC6494o8.r(f53, 0.012f, 0.011f, c9382yv1.c), c9382yv1.a(-1378561), c9382yv1.c());
        L93.c(canvas, c9382yv1, c9650zv1, (c9382yv1.c * 0.92f) + c9382yv1.b);
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void d(float f) {
        this.l = f * 0.56f;
        this.n = -1;
    }
}
