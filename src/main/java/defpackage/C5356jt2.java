package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;

/* JADX INFO: renamed from: jt2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5356jt2 extends View {
    public final float O;
    public final float P;
    public final Paint Q;
    public final Paint R;
    public final Paint S;
    public final int[] T;
    public final /* synthetic */ C5624kt2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5356jt2(C5624kt2 c5624kt2, Context context) {
        super(context);
        this.U = c5624kt2;
        float f = context.getResources().getDisplayMetrics().density;
        this.O = f;
        this.P = 22.0f * f;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f * f);
        paint.setColor(Color.rgb(255, 40, 40));
        this.Q = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(f * 7.0f);
        paint2.setColor(-1);
        this.R = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(Color.rgb(255, 40, 40));
        this.S = paint3;
        this.T = new int[2];
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C5624kt2 c5624kt2 = this.U;
        AbstractC8159uM.w(c5624kt2.c, new C1873Sa(19, jUptimeMillis), true);
        if (c5624kt2.c.isEmpty()) {
            c5624kt2.b.post(new RunnableC4554gt2(c5624kt2, 1));
            return;
        }
        int[] iArr = this.T;
        getLocationOnScreen(iArr);
        for (C5088it2 c5088it2 : c5624kt2.c) {
            long j = jUptimeMillis - c5088it2.c;
            int i = 255;
            if (j >= 2100) {
                i = AbstractC9316yf3.i((int) (((2500 - j) * ((long) 255)) / 400), 0, 255);
            }
            float f = c5088it2.a - iArr[0];
            float f2 = c5088it2.b - iArr[1];
            Paint paint = this.R;
            paint.setAlpha(i);
            Paint paint2 = this.Q;
            paint2.setAlpha(i);
            Paint paint3 = this.S;
            paint3.setAlpha(i);
            float f3 = this.P;
            canvas.drawCircle(f, f2, f3, paint);
            canvas.drawCircle(f, f2, f3, paint2);
            canvas.drawCircle(f, f2, this.O * 4.0f, paint3);
            float f4 = f3 * 0.6f;
            canvas.drawLine((f - f3) - f4, f2, f - f3, f2, paint2);
            canvas.drawLine(f + f3, f2, f + f3 + f4, f2, paint2);
            canvas.drawLine(f, (f2 - f3) - f4, f, f2 - f3, paint2);
            canvas.drawLine(f, f2 + f3, f, f2 + f3 + f4, paint2);
        }
        postInvalidateOnAnimation();
    }
}
