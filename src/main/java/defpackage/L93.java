package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class L93 {
    public static C6986pz0 a;

    public static String a(C9382yv1 c9382yv1) {
        if (c9382yv1.g && c9382yv1.b()) {
            return c9382yv1.o.a;
        }
        EnumC5004ia1 enumC5004ia1 = c9382yv1.h;
        if (enumC5004ia1 == EnumC5004ia1.P) {
            return c9382yv1.o.b;
        }
        if (enumC5004ia1 == EnumC5004ia1.Q) {
            return c9382yv1.o.c;
        }
        if (enumC5004ia1 == EnumC5004ia1.R) {
            return c9382yv1.o.d;
        }
        return enumC5004ia1 == EnumC5004ia1.S ? c9382yv1.o.e : c9382yv1.o.f;
    }

    public static void b(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1, float f) {
        float f2 = c9382yv1.a;
        float f3 = c9382yv1.b;
        float f4 = c9382yv1.c;
        Paint paint = c9650zv1.f;
        paint.setShader(null);
        float f5 = f * 0.3f;
        paint.setTextSize(f5);
        float fMeasureText = paint.measureText(c9382yv1.n);
        if (fMeasureText > 0.0f) {
            paint.setTextSize((f / fMeasureText) * paint.getTextSize());
        }
        float textSize = paint.getTextSize();
        float f6 = f / 2.0f;
        float f7 = f2 - f6;
        float f8 = f2 + f6;
        paint.setShader(new LinearGradient(f7, 0.0f, f8, 0.0f, new int[]{c9382yv1.f(c9382yv1.l), -1, c9382yv1.g(c9382yv1.k), -34081}, (float[]) null, Shader.TileMode.CLAMP));
        float f9 = ((c9382yv1.p ? 0.1f : 0.2f) * textSize) + f3;
        canvas.drawText(c9382yv1.n, f2, f9, paint);
        paint.setShader(null);
        float f10 = f9 - (1.15f * textSize);
        Paint paint2 = c9650zv1.d;
        paint2.setShader(null);
        paint2.setColor(T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * 150)));
        paint2.setStrokeWidth(f4 * 0.008f);
        canvas.drawLine(f7, f10, f7 + f5, f10, paint2);
        canvas.drawLine(f8 - f5, f10, f8, f10, paint2);
        boolean z = c9382yv1.p;
        Paint paint3 = c9650zv1.i;
        float f11 = 7.0f;
        if (z) {
            paint3.setColor(T93.e(-460036, 217));
            paint3.setTextSize(AbstractC9316yf3.h(0.26f * textSize, 7.0f, 13.0f));
            paint3.setLetterSpacing(0.18f);
            canvas.drawText(c9382yv1.o.h, f2, (paint3.getTextSize() * 0.36f) + f10, paint3);
            paint3.setLetterSpacing(0.0f);
        }
        float f12 = textSize * 0.62f;
        float f13 = f12 / 2.0f;
        float f14 = (textSize * 0.3f) + f9 + f13;
        if (c9382yv1.g) {
            paint.setShader(null);
            paint.setTextSize(0.52f * textSize);
            paint.setColor(-42386);
            canvas.drawText(c9382yv1.o.g, f2, (paint.getTextSize() * 0.35f) + f14, paint);
        } else {
            int i = c9382yv1.p ? 34 : 22;
            float f15 = c9382yv1.d * 6.2831855f;
            float f16 = i;
            float f17 = f / f16;
            Paint paint4 = c9650zv1.c;
            paint4.setShader(null);
            paint4.setStrokeWidth(AbstractC9316yf3.b(0.42f * f17, 1.2f));
            int i2 = 0;
            while (i2 < i) {
                float f18 = i2;
                float fSin = (float) Math.sin((f18 / (f16 - 1.0f)) * 3.1415927f);
                float fR = AbstractC6494o8.r(c9382yv1.f, 0.78f, 0.22f, AbstractC6494o8.r((Math.abs((float) Math.sin((0.19f * f18) + (2.7f * f15))) * 0.3f) + (Math.abs((float) Math.sin((0.55f * f18) + (f15 * 1.6f))) * 0.7f), 0.9f, 0.1f, f13 * fSin));
                float f19 = ((f18 + 0.5f) * f17) + f7;
                paint4.setColor(T93.e(i2 % 2 == 0 ? c9382yv1.f(c9382yv1.l) : c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * ((115 * fSin) + 140))));
                canvas.drawLine(f19, f14 - fR, f19, f14 + fR, paint4);
                i2++;
                f11 = 7.0f;
                f16 = f16;
            }
        }
        float f20 = f11;
        if (c9382yv1.p) {
            paint3.setColor(T93.e(-7035976, 255));
            paint3.setTextSize(AbstractC9316yf3.h(textSize * 0.24f, f20, 12.0f));
            paint3.setLetterSpacing(0.14f);
            canvas.drawText(a(c9382yv1), f2, (paint3.getTextSize() * 1.6f) + (f12 * 0.5f) + f14, paint3);
            paint3.setLetterSpacing(0.0f);
        }
    }

    public static void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1, float f) {
        float f2 = c9382yv1.a;
        float f3 = c9382yv1.c;
        float f4 = f3 * (c9382yv1.p ? 0.1f : 0.14f);
        Paint paint = c9650zv1.f;
        paint.setShader(null);
        paint.setTextSize(f4);
        paint.setLetterSpacing(0.16f);
        float fMeasureText = paint.measureText(c9382yv1.n);
        Paint paint2 = c9650zv1.d;
        paint2.setShader(null);
        paint2.setColor(T93.e(c9382yv1.g(c9382yv1.k), (int) (c9382yv1.c() * 110)));
        paint2.setStrokeWidth(f3 * 0.006f);
        float f5 = fMeasureText * 0.62f;
        float f6 = f - (0.95f * f4);
        canvas.drawLine(f2 - f5, f6, f2 + f5, f6, paint2);
        float f7 = fMeasureText / 2.0f;
        paint.setShader(new LinearGradient(f2 - f7, 0.0f, f2 + f7, 0.0f, new int[]{c9382yv1.f(c9382yv1.l), -1, c9382yv1.g(c9382yv1.k)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawText(c9382yv1.n, f2, f, paint);
        paint.setShader(null);
        paint.setLetterSpacing(0.0f);
        boolean z = c9382yv1.g;
        Paint paint3 = c9650zv1.i;
        if (z) {
            paint3.setColor(-42386);
            paint3.setTextSize(f4 * 0.62f);
            paint3.setLetterSpacing(0.2f);
            canvas.drawText(c9382yv1.o.g, f2, (f4 * 1.15f) + f, paint3);
            paint3.setLetterSpacing(0.0f);
            return;
        }
        if (c9382yv1.p) {
            paint3.setColor(T93.e(-7035976, 255));
            paint3.setTextSize(0.58f * f4);
            paint3.setLetterSpacing(0.16f);
            canvas.drawText(a(c9382yv1), f2, (f4 * 1.15f) + f, paint3);
            paint3.setLetterSpacing(0.0f);
        }
    }

    public static int d(int i, String str) {
        if (i != 429) {
            return 1;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (AbstractC5868ln2.x(lowerCase, "per-day", false) || AbstractC5868ln2.x(lowerCase, "per day", false) || AbstractC5868ln2.x(lowerCase, "daily", false)) {
            return 2;
        }
        if (AbstractC5868ln2.x(lowerCase, "per-min", false) || AbstractC5868ln2.x(lowerCase, "per minute", false)) {
            return 3;
        }
        return (AbstractC5868ln2.x(lowerCase, "upstream", false) || AbstractC5868ln2.x(lowerCase, "provider returned", false) || AbstractC5868ln2.x(lowerCase, "temporarily", false)) ? 4 : 5;
    }
}
