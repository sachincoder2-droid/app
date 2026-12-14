package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class E91 extends View {
    public final C9650zv1 O;
    public final C9382yv1 P;
    public final C0088Av1 Q;
    public EnumC0400Dv1 R;
    public final boolean S;
    public AbstractC0296Cv1 T;
    public ValueAnimator U;
    public int V;

    public E91(Context context) {
        super(context);
        this.O = new C9650zv1(context);
        C9382yv1 c9382yv1 = new C9382yv1();
        this.P = c9382yv1;
        this.Q = new C0088Av1();
        this.R = EnumC0400Dv1.T;
        boolean zC = J93.c(context);
        this.S = zC;
        this.T = V93.k(this.R, zC);
        c9382yv1.n = "M.A.Y.A";
        c9382yv1.h = EnumC5004ia1.Q;
    }

    public final void a() {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(this.R.P);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C3783e11(this, 1));
        valueAnimatorOfFloat.start();
        this.U = valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        Object nu1;
        super.onAttachedToWindow();
        try {
            nu1 = Z93.h(getContext());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        C9382yv1 c9382yv1 = this.P;
        Object obj = c9382yv1.o;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        c9382yv1.o = (C8846wv1) nu1;
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.U = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight());
        if (fMin <= 0.0f) {
            return;
        }
        float width = getWidth() / 2.0f;
        C9382yv1 c9382yv1 = this.P;
        c9382yv1.a = width;
        c9382yv1.b = getHeight() / 2.0f;
        c9382yv1.c = fMin / 2.0f;
        float f = c9382yv1.f;
        float f2 = c9382yv1.e;
        c9382yv1.f = (AbstractC9316yf3.h(f2 > f ? 0.45f : 0.12f, 0.0f, 1.0f) * (f2 - f)) + f;
        c9382yv1.p = false;
        EnumC5004ia1 enumC5004ia1 = c9382yv1.h;
        float f3 = c9382yv1.e;
        C0088Av1 c0088Av1 = this.Q;
        c9382yv1.i = c0088Av1.a(enumC5004ia1, f3);
        c9382yv1.j = Math.round(c0088Av1.b * 8.0f) / 8.0f;
        this.T.b(canvas, c9382yv1, this.O);
    }

    public final void setAccent(int i) {
        C9382yv1 c9382yv1 = this.P;
        c9382yv1.k = i;
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        fArr[0] = (fArr[0] + 28.0f) % 360.0f;
        fArr[1] = AbstractC9316yf3.h(fArr[1] * 0.85f, 0.0f, 1.0f);
        fArr[2] = 1.0f;
        c9382yv1.l = Color.HSVToColor(fArr);
        invalidate();
    }

    public final void setHudLook(C3752du0 c3752du0) {
        C9382yv1 c9382yv1 = this.P;
        if (AbstractC2894ag3.b(c9382yv1.s, c3752du0)) {
            return;
        }
        c9382yv1.s = c3752du0;
        invalidate();
    }

    public final void setLevel(float f) {
        this.P.e = AbstractC9316yf3.h(f, 0.0f, 1.0f);
    }

    public final void setMuted(boolean z) {
        C9382yv1 c9382yv1 = this.P;
        if (c9382yv1.g != z) {
            c9382yv1.g = z;
            invalidate();
        }
    }

    public final void setState(EnumC5004ia1 enumC5004ia1) {
        C9382yv1 c9382yv1 = this.P;
        if (c9382yv1.h != enumC5004ia1) {
            c9382yv1.h = enumC5004ia1;
            invalidate();
        }
    }

    public final void setStyle(EnumC0400Dv1 enumC0400Dv1) {
        if (enumC0400Dv1 == this.R) {
            return;
        }
        this.R = enumC0400Dv1;
        this.T = V93.k(enumC0400Dv1.b(J93.b(getContext())), this.S);
        if (isAttachedToWindow()) {
            a();
        }
        invalidate();
    }

    public final void setTheme(EnumC1543Ov1 enumC1543Ov1) {
        C9382yv1 c9382yv1 = this.P;
        if (c9382yv1.m != enumC1543Ov1) {
            c9382yv1.m = enumC1543Ov1;
            invalidate();
        }
    }

    public final void setTitle(String str) {
        this.P.n = AbstractC0450Ei.E(str.toUpperCase(Locale.ROOT).toCharArray());
        invalidate();
    }
}
