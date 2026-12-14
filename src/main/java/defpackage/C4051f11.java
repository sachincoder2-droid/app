package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: f11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4051f11 extends View {
    public static final int[] i0 = {-16718337, -14059009, -8630785, -45614, -34215, -13246326, -16718337};
    public final float O;
    public final float P;
    public final float Q;
    public final Paint R;
    public final Paint S;
    public final Paint T;
    public final Path U;
    public final Matrix V;
    public float W;
    public float a0;
    public SweepGradient b0;
    public LinearGradient c0;
    public LinearGradient d0;
    public LinearGradient e0;
    public LinearGradient f0;
    public float g0;
    public final ValueAnimator h0;

    public C4051f11(Context context) {
        super(context);
        float f = getResources().getDisplayMetrics().density;
        this.O = 4.5f * f;
        this.P = 34.0f * f;
        float f2 = f * 42.0f;
        this.Q = f2;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.R = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.S = paint2;
        this.T = new Paint(1);
        this.U = new Path();
        this.V = new Matrix();
        this.a0 = f2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 6.2831855f);
        valueAnimatorOfFloat.setDuration(6000L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C3783e11(this, 0));
        this.h0 = valueAnimatorOfFloat;
    }

    public static int c(float f, float f2) {
        return Color.HSVToColor(new float[]{(f + f2) % 360.0f, 0.85f, 1.0f});
    }

    public final void a(Canvas canvas, LinearGradient linearGradient, int i, float f, float f2, float f3, float f4, float f5) {
        Paint paint = this.T;
        if (linearGradient != null) {
            paint.setShader(linearGradient);
            paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            paint.setAlpha(AbstractC9316yf3.i((int) (58 * f5), 0, 255));
            canvas.drawRect(f, f2, f3, f4, paint);
        }
    }

    public final void b(Canvas canvas, float f, float f2, int i) {
        DashPathEffect dashPathEffect = new DashPathEffect(new float[]{f, this.W - f}, f2);
        Paint paint = this.S;
        paint.setPathEffect(dashPathEffect);
        paint.setShader(null);
        paint.setColor(i);
        float f3 = this.O;
        paint.setStrokeWidth(3.5f * f3);
        paint.setAlpha(60);
        Path path = this.U;
        canvas.drawPath(path, paint);
        paint.setColor(-1);
        paint.setStrokeWidth(f3 * 1.3f);
        paint.setAlpha(230);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.h0.start();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.h0.cancel();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f || this.W <= 0.0f) {
            return;
        }
        float f = this.g0;
        float f2 = f / 6.2831855f;
        float f3 = f2 * 360.0f;
        float fSin = (((((float) Math.sin(f * 2.0f)) * 0.5f) + 0.5f) * 0.4f) + 0.6f;
        a(canvas, this.c0, c(f3, 0.0f), 0.0f, 0.0f, width, this.P, fSin);
        LinearGradient linearGradient = this.d0;
        int iC = c(f3, 200.0f);
        float f4 = this.P;
        a(canvas, linearGradient, iC, 0.0f, height - f4, width, height, fSin);
        a(canvas, this.e0, c(f3, 90.0f), 0.0f, 0.0f, this.P, height, fSin);
        a(canvas, this.f0, c(f3, 280.0f), width - f4, 0.0f, width, height, fSin);
        SweepGradient sweepGradient = this.b0;
        if (sweepGradient == null) {
            return;
        }
        Matrix matrix = this.V;
        matrix.setRotate(f3, width / 2.0f, height / 2.0f);
        sweepGradient.setLocalMatrix(matrix);
        Paint paint = this.R;
        paint.setShader(sweepGradient);
        float f5 = this.O;
        paint.setStrokeWidth(5.0f * f5);
        paint.setAlpha(AbstractC9316yf3.i((int) (70 * fSin), 0, 255));
        Path path = this.U;
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(2.2f * f5);
        paint.setAlpha(AbstractC9316yf3.i((int) (120 * fSin), 0, 255));
        canvas.drawPath(path, paint);
        paint.setStrokeWidth(f5);
        paint.setAlpha(AbstractC9316yf3.i((int) (255 * fSin), 0, 255));
        canvas.drawPath(path, paint);
        float f6 = this.W;
        float f7 = 0.14f * f6;
        float f8 = ((f2 % 1.0f) + 1.0f) % 1.0f;
        b(canvas, f7, (1.0f - f8) * f6, -1);
        b(canvas, f7 * 0.6f, (1.0f - ((f8 + 0.5f) % 1.0f)) * this.W, Color.HSVToColor(new float[]{(f3 + 150.0f) % 360.0f, 0.55f, 1.0f}));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        super.onSizeChanged(i, i2, i3, i4);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        int i5 = Build.VERSION.SDK_INT;
        float f = this.Q;
        if (i5 >= 31 && (rootWindowInsets = getRootWindowInsets()) != null) {
            RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
            int radius = roundedCorner != null ? roundedCorner.getRadius() : 0;
            if (radius > 0) {
                f = radius;
            }
        }
        this.a0 = f;
        float f2 = i;
        float f3 = i2;
        float f4 = this.O / 2.0f;
        Path path = this.U;
        path.reset();
        RectF rectF = new RectF(f4, f4, f2 - f4, f3 - f4);
        float f5 = this.a0;
        path.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        this.W = new PathMeasure(path, true).getLength();
        this.b0 = new SweepGradient(f2 / 2.0f, f3 / 2.0f, i0, (float[]) null);
        int[] iArr = {-1, 0};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.c0 = new LinearGradient(0.0f, 0.0f, 0.0f, this.P, iArr, (float[]) null, tileMode);
        float f6 = this.P;
        this.d0 = new LinearGradient(0.0f, f3, 0.0f, f3 - f6, iArr, (float[]) null, tileMode);
        this.e0 = new LinearGradient(0.0f, 0.0f, this.P, 0.0f, iArr, (float[]) null, tileMode);
        this.f0 = new LinearGradient(f2, 0.0f, f2 - f6, 0.0f, iArr, (float[]) null, tileMode);
    }
}
