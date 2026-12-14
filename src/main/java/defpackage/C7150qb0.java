package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: qb0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7150qb0 extends View {
    public List O;
    public final ArrayList P;
    public int Q;
    public int R;
    public boolean S;
    public final float T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public boolean e0;
    public float f0;
    public String g0;

    public C7150qb0(Context context) {
        super(context);
        this.O = Q50.O;
        this.P = new ArrayList();
        this.Q = 1;
        this.R = 1;
        float f = context.getResources().getDisplayMetrics().density;
        this.T = f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.U = paint;
        this.V = new Paint(1);
        Paint paint2 = new Paint();
        paint2.setColor(352321535);
        paint2.setStrokeWidth(1.0f);
        this.W = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-16777216);
        paint3.setTextSize(14.0f * f);
        paint3.setFakeBoldText(true);
        this.a0 = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setTextSize(11.0f * f);
        paint4.setFakeBoldText(true);
        paint4.setLetterSpacing(0.18f);
        this.b0 = paint4;
        this.c0 = new Paint();
        Paint paint5 = new Paint(1);
        paint5.setStyle(style);
        paint5.setStrokeWidth(f * 2.0f);
        this.d0 = paint5;
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        float f6 = f + f5;
        Paint paint = this.U;
        canvas.drawLine(f, f2, f6, f2, paint);
        float f7 = f2 + f5;
        canvas.drawLine(f, f2, f, f7, paint);
        float f8 = f3 - f5;
        canvas.drawLine(f3, f2, f8, f2, paint);
        canvas.drawLine(f3, f2, f3, f7, paint);
        canvas.drawLine(f, f4, f6, f4, paint);
        float f9 = f4 - f5;
        canvas.drawLine(f, f4, f, f9, paint);
        canvas.drawLine(f3, f4, f8, f4, paint);
        canvas.drawLine(f3, f4, f3, f9, paint);
    }

    public final float getProgress() {
        return this.f0;
    }

    public final boolean getScanning() {
        return this.e0;
    }

    public final String getVerdict() {
        return this.g0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        ArrayList arrayList;
        float f;
        float f2;
        Canvas canvas2 = canvas;
        int i = 1;
        super.onDraw(canvas);
        long jUptimeMillis = SystemClock.uptimeMillis();
        float width = getWidth();
        float height = getHeight();
        float f3 = this.T;
        float f4 = 32 * f3;
        float f5 = f4;
        while (true) {
            paint = this.W;
            if (f5 >= width) {
                break;
            }
            canvas.drawLine(f5, 0.0f, f5, height, paint);
            f5 += f4;
        }
        for (float f6 = f4; f6 < height; f6 += f4) {
            canvas.drawLine(0.0f, f6, width, f6, paint);
        }
        boolean z = this.e0;
        Paint paint2 = this.U;
        if (z) {
            float f7 = ((jUptimeMillis % 1800) / 1800.0f) * height;
            Paint paint3 = this.c0;
            float f8 = f7 - (70 * f3);
            paint3.setShader(new LinearGradient(0.0f, f8, 0.0f, f7, 5209343, 1716485375, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, AbstractC9316yf3.b(f8, 0.0f), width, f7, paint3);
            paint2.setColor(-578837761);
            paint2.setStrokeWidth(f3 * 2.0f);
            canvas.drawLine(0.0f, f7, width, f7, paint2);
        }
        paint2.setColor(-11567873);
        float f9 = f3 * 3.0f;
        paint2.setStrokeWidth(f9);
        float f10 = 10 * f3;
        float f11 = 26 * f3;
        float f12 = f9;
        a(canvas, f10, f10, width - f10, height - f10, f11);
        float fMax = Math.max(width / this.Q, height / this.R);
        float f13 = (width - (this.Q * fMax)) / 2.0f;
        float f14 = (height - (this.R * fMax)) / 2.0f;
        while (true) {
            arrayList = this.P;
            if (arrayList.size() >= this.O.size()) {
                break;
            } else {
                arrayList.add(new RectF());
            }
        }
        Iterator it = this.O.iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            Paint paint4 = this.V;
            if (!zHasNext) {
                ArrayList arrayList2 = arrayList;
                float f15 = f3;
                float f16 = height;
                float f17 = width;
                int i3 = i;
                Canvas canvas3 = canvas2;
                while (arrayList2.size() > this.O.size()) {
                    NK.k(arrayList2, i3);
                }
                float f18 = 22 * f15;
                Paint paint5 = this.b0;
                canvas3.drawText("FACE SCAN", f18, 30 * f15, paint5);
                if (this.e0 && (jUptimeMillis / 500) % 2 == 0) {
                    paint4.setColor(-1096636);
                    f = f11;
                    canvas3.drawCircle(paint5.measureText("FACE SCAN") + f18 + f10, f, 4 * f15, paint4);
                } else {
                    f = f11;
                }
                String str = this.g0;
                if (str == null) {
                    str = this.O.isEmpty() ? "SEARCHING…" : "ANALYSING…";
                }
                canvas3.drawText(str, f18, f16 - f, paint5);
                float f19 = f17 - f18;
                float f20 = f16 - (16 * f15);
                paint4.setColor(872415231);
                float f21 = (4 * f15) + f20;
                float f22 = 2 * f15;
                canvas.drawRoundRect(f18, f20, f19, f21, f22, f22, paint4);
                paint4.setColor(AbstractC2894ag3.b(this.g0, "MATCH FOUND") ? -13315175 : -11567873);
                canvas.drawRoundRect(f18, f20, (AbstractC9316yf3.h(this.f0, 0.0f, 1.0f) * (f19 - f18)) + f18, f21, f22, f22, paint4);
                if (!this.e0) {
                    List list = this.O;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        return;
                    }
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((C6882pb0) it2.next()).e) {
                        }
                    }
                    return;
                }
                postInvalidateOnAnimation();
                return;
            }
            Object next = it.next();
            int i4 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C6882pb0 c6882pb0 = (C6882pb0) next;
            RectF rectF = c6882pb0.a;
            float f23 = (rectF.left * fMax) + f13;
            float f24 = (rectF.right * fMax) + f13;
            if (this.S) {
                float f25 = width - f23;
                f23 = width - f24;
                f24 = f25;
            }
            RectF rectF2 = c6882pb0.a;
            RectF rectF3 = new RectF(f23, (rectF2.top * fMax) + f14, f24, (rectF2.bottom * fMax) + f14);
            RectF rectF4 = (RectF) arrayList.get(i2);
            if (rectF4.isEmpty()) {
                rectF4.set(rectF3);
            } else {
                float f26 = rectF4.left;
                rectF4.left = AbstractC6494o8.c(rectF3.left, f26, 0.35f, f26);
                float f27 = rectF4.top;
                rectF4.top = AbstractC6494o8.c(rectF3.top, f27, 0.35f, f27);
                float f28 = rectF4.right;
                rectF4.right = AbstractC6494o8.c(rectF3.right, f28, 0.35f, f28);
                float f29 = rectF4.bottom;
                rectF4.bottom = AbstractC6494o8.c(rectF3.bottom, f29, 0.35f, f29);
            }
            float fCenterX = rectF4.centerX();
            float fCenterY = rectF4.centerY();
            float fMax2 = Math.max(rectF4.width(), rectF4.height()) * 0.66f;
            Paint paint6 = this.d0;
            int i5 = c6882pb0.d;
            int i6 = i5 & 16777215;
            paint6.setColor(i6 | (-1728053248));
            float f30 = height;
            float f31 = 8 * f3;
            ArrayList arrayList3 = arrayList;
            paint6.setPathEffect(new DashPathEffect(new float[]{f10, f31}, (jUptimeMillis / 12) % 1000));
            canvas2.drawCircle(fCenterX, fCenterY, fMax2, paint6);
            paint6.setPathEffect(null);
            paint2.setColor(i5);
            float f32 = f12;
            paint2.setStrokeWidth(f32);
            RectF rectF5 = new RectF((fCenterX - fMax2) - f31, (fCenterY - fMax2) - f31, fCenterX + fMax2 + f31, fCenterY + fMax2 + f31);
            float f33 = -(((jUptimeMillis % 3000) / 3000.0f) * 360.0f);
            C6882pb0 c6882pb1 = c6882pb0;
            Paint paint7 = paint2;
            canvas.drawArc(rectF5, f33, 40.0f, false, paint7);
            canvas.drawArc(rectF5, f33 + 180.0f, 40.0f, false, paint7);
            paint2.setStrokeWidth(f32);
            a(canvas, rectF4.left, rectF4.top, rectF4.right, rectF4.bottom, Math.min(rectF4.width(), rectF4.height()) * 0.24f);
            float[] fArr = new float[10];
            int i7 = 0;
            while (i7 < 5) {
                int i8 = i7 * 2;
                C6882pb0 c6882pb2 = c6882pb1;
                float[] fArr2 = c6882pb2.b;
                float f34 = (fArr2[i8] * fMax) + f13;
                if (this.S) {
                    f34 = width - f34;
                }
                fArr[i8] = f34;
                int i9 = i8 + 1;
                fArr[i9] = (fArr2[i9] * fMax) + f14;
                i7++;
                c6882pb1 = c6882pb2;
            }
            C6882pb0 c6882pb3 = c6882pb1;
            paint2.setColor(i6 | (-2013265920));
            paint2.setStrokeWidth(1.5f * f3);
            float f35 = fArr[0];
            float f36 = fArr[1];
            float f37 = fArr[2];
            float f38 = fArr[3];
            float f39 = width;
            Paint paint8 = paint2;
            canvas.drawLine(f35, f36, f37, f38, paint8);
            canvas.drawLine(fArr[0], fArr[1], fArr[4], fArr[5], paint8);
            canvas.drawLine(fArr[2], fArr[3], fArr[4], fArr[5], paint8);
            canvas.drawLine(fArr[4], fArr[5], fArr[6], fArr[7], paint8);
            canvas.drawLine(fArr[4], fArr[5], fArr[8], fArr[9], paint8);
            canvas.drawLine(fArr[6], fArr[7], fArr[8], fArr[9], paint8);
            paint4.setColor(i5);
            for (int i10 = 0; i10 < 5; i10++) {
                int i11 = i10 * 2;
                canvas2.drawCircle(fArr[i11], fArr[i11 + 1], 3.5f * f3, paint4);
            }
            if (c6882pb3.e) {
                float f40 = (jUptimeMillis % 1200) / 1200.0f;
                paint2.setColor(i6 | (((int) ((1.0f - f40) * 200)) << 24));
                paint2.setStrokeWidth(f32);
                float f41 = ((f40 * 0.3f) + 1.0f) * fMax2;
                f2 = fCenterX;
                canvas2.drawCircle(f2, fCenterY, f41, paint2);
            } else {
                f2 = fCenterX;
            }
            Paint paint9 = this.a0;
            String str2 = c6882pb3.c;
            float fMeasureText = (16 * f3) + paint9.measureText(str2);
            float f42 = rectF4.top - (30 * f3);
            float f43 = 4 * f3;
            float fB = AbstractC9316yf3.b(f42, f43);
            float fH = AbstractC9316yf3.h(f2 - (fMeasureText / 2.0f), f43, (f39 - fMeasureText) - f43);
            paint4.setColor(i5);
            float f44 = 12 * f3;
            float f45 = f3;
            Canvas canvas4 = canvas2;
            canvas.drawRoundRect(fH, fB, fH + fMeasureText, (24 * f3) + fB, f44, f44, paint4);
            canvas4.drawText(str2, f31 + fH, (17 * f45) + fB, paint9);
            canvas2 = canvas4;
            paint2 = paint2;
            f3 = f45;
            i2 = i4;
            height = f30;
            arrayList = arrayList3;
            f12 = f32;
            width = f39;
            i = 1;
        }
    }

    public final void setProgress(float f) {
        this.f0 = f;
        invalidate();
    }

    public final void setScanning(boolean z) {
        this.e0 = z;
        invalidate();
    }

    public final void setVerdict(String str) {
        this.g0 = str;
        invalidate();
    }
}
