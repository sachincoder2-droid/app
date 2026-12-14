package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: di0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3704di0 extends AbstractC0296Cv1 {
    public final Path e;
    public final StringBuilder f;
    public final StringBuilder g;

    public C3704di0() {
        super(EnumC0400Dv1.FRIDAY);
        this.e = new Path();
        this.f = new StringBuilder(48);
        this.g = new StringBuilder(4);
    }

    public static void e(Canvas canvas, C9650zv1 c9650zv1, float f, float f2, float f3, float f4, float f5) {
        canvas.drawLine(f, f2, (f4 * f3) + f, f2, c9650zv1.d);
        canvas.drawLine(f, f2, f, (f3 * f5) + f2, c9650zv1.d);
    }

    @Override // defpackage.AbstractC0296Cv1
    public final void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        String str;
        float f = c9382yv1.f;
        float fA = a(c9382yv1, 1.0f);
        float f2 = c9382yv1.c * 0.96f;
        float f3 = c9382yv1.a;
        float f4 = f3 - f2;
        float f5 = f3 + f2;
        float f6 = c9382yv1.b;
        float f7 = f6 - f2;
        float f8 = f6 + f2;
        Paint paint = c9650zv1.a;
        paint.setShader(null);
        paint.setColor(T93.e(-15595006, (int) (c9382yv1.c() * 150)));
        RectF rectF = c9650zv1.j;
        rectF.set(f4, f7, f5, f8);
        float f9 = c9382yv1.c * 0.06f;
        canvas.drawRoundRect(rectF, f9, f9, paint);
        Paint paint2 = c9650zv1.b;
        paint2.setShader(null);
        float f10 = 50;
        paint2.setColor(T93.e(-34280, (int) (c9382yv1.c() * ((f10 * f) + 40))));
        paint2.setStrokeWidth(c9382yv1.c * 0.008f);
        float f11 = c9382yv1.c * 0.06f;
        canvas.drawRoundRect(rectF, f11, f11, paint2);
        float f12 = c9382yv1.c;
        float f13 = f12 * 0.28f;
        float f14 = fA * 6.2831855f;
        float fR = AbstractC6494o8.r((float) Math.sin(f14 * 2.0f), 0.5f, 0.5f, f12 * 0.03f);
        float fC = c9382yv1.c();
        Paint paint3 = c9650zv1.d;
        paint3.setShader(null);
        paint3.setStrokeWidth(c9382yv1.c * 0.022f);
        float f15 = 235;
        paint3.setColor(T93.e(-19396, (int) (fC * f15)));
        float f16 = f4 + fR;
        float f17 = f7 + fR;
        float f18 = f14;
        float f19 = f7;
        e(canvas, c9650zv1, f16, f17, f13, 1.0f, 1.0f);
        float f20 = f5 - fR;
        e(canvas, c9650zv1, f20, f17, f13, -1.0f, 1.0f);
        float f21 = f8 - fR;
        e(canvas, c9650zv1, f16, f21, f13, 1.0f, -1.0f);
        e(canvas, c9650zv1, f20, f21, f13, -1.0f, -1.0f);
        float f22 = f2 * 0.44f;
        f(canvas, c9382yv1, c9650zv1, ((0.08f * f) + 1.0f) * f22, fA * 60.0f, -34280, 0.02f, 225);
        f(canvas, c9382yv1, c9650zv1, f2 * 0.27f, (-fA) * 110.0f, -19396, 0.012f, 170);
        paint3.setShader(null);
        paint3.setStrokeWidth(c9382yv1.c * 0.012f);
        paint3.setColor(T93.e(-19396, (int) (c9382yv1.c() * 200)));
        float f23 = f2 * 0.1f;
        float f24 = f2 * 0.17f;
        float f25 = c9382yv1.a;
        float f26 = c9382yv1.b;
        canvas.drawLine(f25 - f24, f26, f25 - f23, f26, paint3);
        float f27 = c9382yv1.a;
        float f28 = c9382yv1.b;
        canvas.drawLine(f27 + f23, f28, f27 + f24, f28, paint3);
        float f29 = c9382yv1.a;
        float f30 = c9382yv1.b;
        canvas.drawLine(f29, f30 - f24, f29, f30 - f23, paint3);
        float f31 = c9382yv1.a;
        float f32 = c9382yv1.b;
        canvas.drawLine(f31, f32 + f23, f31, f32 + f24, paint3);
        c9650zv1.b(canvas, c9382yv1.a, c9382yv1.b, AbstractC6494o8.r(f, 0.03f, 0.014f, c9382yv1.c), -6209, c9382yv1.c());
        float f33 = c9382yv1.d * 2.0f;
        float f34 = f33 - ((int) f33);
        if (f34 < 0.0f) {
            f34 += 1.0f;
        }
        float fC2 = AbstractC6494o8.c(f8, f19, f34, f19);
        paint3.setShader(null);
        paint3.setStrokeWidth(c9382yv1.c * 0.01f);
        for (int i = 6; i > 0; i--) {
            float f35 = i;
            float f36 = fC2 - ((c9382yv1.c * f35) * 0.022f);
            if (f36 >= f19) {
                paint3.setColor(T93.e(-34280, (int) (c9382yv1.c() * (1.0f - (f35 / 6.0f)) * 70)));
                canvas.drawLine(f4, f36, f5, f36, paint3);
            }
        }
        paint3.setColor(T93.e(-6209, (int) (c9382yv1.c() * 220)));
        canvas.drawLine(f4, fC2, f5, fC2, paint3);
        float f37 = 0.2f;
        float f38 = f5 - (f2 * 0.2f);
        float f39 = (0.34f * f2) + f19;
        float f40 = f2 * 0.03f;
        float f41 = f2 * 0.045f;
        paint3.setShader(null);
        paint3.setStrokeWidth(f40);
        int i2 = 0;
        while (i2 < 4) {
            float f42 = i2;
            float fR2 = AbstractC6494o8.r(f, 0.8f, f37, (Math.abs((float) Math.sin(AbstractC6494o8.r(f42, 0.6f, 1.7f, f18))) * 0.88f) + 0.12f);
            float f43 = (f42 * f41) + f38;
            paint3.setColor(T93.e(-34280, (int) (c9382yv1.c() * f10)));
            float f44 = f39 + f22;
            float f45 = f19;
            float f46 = f18;
            int i3 = i2;
            float f47 = f40;
            float f48 = f37;
            canvas.drawLine(f43, f39, f43, f44, paint3);
            paint3.setColor(T93.e(i3 == 3 ? -6209 : -19396, (int) (c9382yv1.c() * f15)));
            canvas.drawLine(f43, f44, f43, f44 - (fR2 * f22), paint3);
            i2 = i3 + 1;
            f19 = f45;
            f40 = f47;
            f18 = f46;
            f37 = f48;
        }
        float f49 = f40;
        float f50 = f19;
        Paint paint4 = c9650zv1.g;
        float f51 = f2 * 0.11f;
        paint4.setTextSize(f51);
        paint4.setColor(T93.e(-19396, (int) (c9382yv1.c() * 215)));
        StringBuilder sb = this.g;
        sb.setLength(0);
        if (c9382yv1.g) {
            sb.append("---");
        } else {
            int i4 = AbstractC9316yf3.i((int) (f * 100.0f), 0, 99);
            sb.append('0');
            sb.append((char) ((i4 / 10) + 48));
            sb.append((char) ((i4 % 10) + 48));
        }
        canvas.drawText(sb, 0, sb.length(), f38 - (0.02f * f2), f39 - (0.06f * f2), paint4);
        StringBuilder sb2 = this.f;
        sb2.setLength(0);
        int i5 = (int) (64.0f * fA);
        for (int i6 = 0; i6 < 22; i6++) {
            int i7 = (((i5 / 4) + i6) * 374761393) - 1239016699;
            int i8 = (i7 ^ (i7 >>> 13)) * 1274126177;
            sb2.append("0123456789ABCDEF".charAt(AbstractC9316yf3.i((int) ((((i8 ^ (i8 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f) * 16.0f), 0, 15)));
            if (i6 % 4 == 3) {
                sb2.append(' ');
            }
        }
        float f52 = f2 * 0.085f;
        paint4.setTextSize(f52);
        paint4.setColor(T93.e(-34280, (int) (c9382yv1.c() * 120)));
        canvas.save();
        float f53 = f4 + f23;
        rectF.set(f53, f50, f5 - f23, (0.18f * f2) + f50);
        canvas.clipRect(rectF);
        int length = sb2.length();
        float f54 = 3.0f * fA;
        float f55 = f54 - ((int) f54);
        if (f55 < 0.0f) {
            f55 += 1.0f;
        }
        float f56 = f2 * 0.13f;
        canvas.drawText(sb2, 0, length, f53 - ((f55 * f2) * 0.25f), f56 + f50, paint4);
        canvas.restore();
        float f57 = (0.12f * f2) + f4;
        float f58 = f8 - (0.14f * f2);
        paint4.setTextSize(0.15f * f2);
        paint4.setColor(T93.e(-6209, (int) (c9382yv1.c() * 240)));
        canvas.drawText(c9382yv1.n, f57, f58, paint4);
        float fMeasureText = paint4.measureText(c9382yv1.n);
        float f59 = fA * 8.0f;
        float f60 = f59 - ((int) f59);
        if (f60 < 0.0f) {
            f60 += 1.0f;
        }
        if (f60 < 0.5f) {
            paint.setShader(null);
            paint.setColor(T93.e(-19396, (int) (c9382yv1.c() * f15)));
            float f61 = fMeasureText + f57 + f49;
            canvas.drawRect(f61, f58 - f51, (0.055f * f2) + f61, (f2 * 0.015f) + f58, paint);
        }
        paint4.setTextSize(f52);
        paint4.setColor(T93.e(c9382yv1.g ? -42386 : -34280, (int) (c9382yv1.c() * 190)));
        if (c9382yv1.g && c9382yv1.b()) {
            str = c9382yv1.o.a;
        } else {
            EnumC5004ia1 enumC5004ia1 = c9382yv1.h;
            if (enumC5004ia1 == EnumC5004ia1.P) {
                str = c9382yv1.o.b;
            } else if (enumC5004ia1 == EnumC5004ia1.Q) {
                str = c9382yv1.o.c;
            } else if (enumC5004ia1 == EnumC5004ia1.R) {
                str = c9382yv1.o.d;
            } else {
                str = enumC5004ia1 == EnumC5004ia1.S ? c9382yv1.o.e : c9382yv1.o.f;
            }
        }
        canvas.drawText(str, f57, f56 + f58, paint4);
    }

    public final void f(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1, float f, float f2, int i, float f3, int i2) {
        Path path = this.e;
        path.reset();
        for (int i3 = 0; i3 < 6; i3++) {
            double d = (i3 * 6.2831855f) / 6.0f;
            float fCos = (((float) Math.cos(d)) * f) + c9382yv1.a;
            float fSin = (((float) Math.sin(d)) * f) + c9382yv1.b;
            if (i3 == 0) {
                path.moveTo(fCos, fSin);
            } else {
                path.lineTo(fCos, fSin);
            }
        }
        path.close();
        canvas.save();
        canvas.rotate(f2, c9382yv1.a, c9382yv1.b);
        c9650zv1.b.setShader(null);
        Paint paint = c9650zv1.b;
        float f4 = i2;
        paint.setColor(T93.e(i, (int) (c9382yv1.c() * 0.22f * f4)));
        paint.setStrokeWidth(c9382yv1.c * f3 * 3.0f);
        canvas.drawPath(path, paint);
        paint.setColor(T93.e(i, (int) (c9382yv1.c() * f4)));
        paint.setStrokeWidth(c9382yv1.c * f3);
        canvas.drawPath(path, paint);
        canvas.restore();
    }
}
