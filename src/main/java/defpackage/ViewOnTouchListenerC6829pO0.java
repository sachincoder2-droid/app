package defpackage;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: pO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC6829pO0 implements View.OnTouchListener {
    public static final int f0 = ViewConfiguration.getTapTimeout();
    public final C5589kl O;
    public final AccelerateInterpolator P;
    public final View Q;
    public RunnableC5804la R;
    public final float[] S;
    public final float[] T;
    public final int U;
    public final int V;
    public final float[] W;
    public final float[] X;
    public final float[] Y;
    public boolean Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public final ListView e0;

    public ViewOnTouchListenerC6829pO0(ListView listView) {
        C5589kl c5589kl = new C5589kl();
        c5589kl.e = Long.MIN_VALUE;
        c5589kl.g = -1L;
        c5589kl.f = 0L;
        this.O = c5589kl;
        this.P = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.S = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.T = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.W = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.X = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.Y = fArr5;
        this.Q = listView;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.U = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.V = f0;
        c5589kl.a = 500;
        c5589kl.b = 500;
        this.e0 = listView;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0051  */
    public final float a(int i, float f, float f2, float f3) {
        float fB;
        float interpolation;
        float fB2 = b(this.S[i] * f2, 0.0f, this.T[i]);
        float fC = c(f2 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.P;
        if (fC >= 0.0f) {
            if (fC > 0.0f) {
                interpolation = accelerateInterpolator.getInterpolation(fC);
            } else {
                fB = 0.0f;
            }
            if (fB == 0.0f) {
                return 0.0f;
            }
            float f4 = this.W[i];
            float f5 = this.X[i];
            float f6 = this.Y[i];
            float f7 = f4 * f3;
            return fB > 0.0f ? b(fB * f7, f5, f6) : -b((-fB) * f7, f5, f6);
        }
        interpolation = -accelerateInterpolator.getInterpolation(-fC);
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB == 0.0f) {
            return 0.0f;
        }
        float f8 = this.W[i];
        float f9 = this.X[i];
        float f10 = this.Y[i];
        float f11 = f8 * f3;
        if (fB > 0.0f) {
        }
    }

    public final float c(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.U;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.c0 && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    public final void d() {
        int i = 0;
        if (this.a0) {
            this.c0 = false;
            return;
        }
        C5589kl c5589kl = this.O;
        c5589kl.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - c5589kl.e);
        int i3 = c5589kl.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        c5589kl.i = i;
        c5589kl.h = c5589kl.a(jCurrentAnimationTimeMillis);
        c5589kl.g = jCurrentAnimationTimeMillis;
    }

    public final boolean e() {
        ListView listView;
        int count;
        C5589kl c5589kl = this.O;
        float f = c5589kl.d;
        int iAbs = (int) (f / Math.abs(f));
        Math.abs(c5589kl.c);
        if (iAbs == 0 || (count = (listView = this.e0).getCount()) == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i = firstVisiblePosition + childCount;
        if (iAbs > 0) {
            if (i >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (iAbs >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        int i2 = 1;
        if (!this.d0) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    d();
                }
            }
            return false;
        }
        this.b0 = true;
        this.Z = false;
        float x = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.Q;
        float fA = a(0, x, width, view2.getWidth());
        float fA2 = a(1, motionEvent.getY(), view.getHeight(), view2.getHeight());
        C5589kl c5589kl = this.O;
        c5589kl.c = fA;
        c5589kl.d = fA2;
        if (!this.c0 && e()) {
            if (this.R == null) {
                this.R = new RunnableC5804la(this, i2);
            }
            this.c0 = true;
            this.a0 = true;
            if (this.Z || (i = this.V) <= 0) {
                this.R.run();
            } else {
                RunnableC5804la runnableC5804la = this.R;
                long j = i;
                Field field = EL2.a;
                view2.postOnAnimationDelayed(runnableC5804la, j);
            }
            this.Z = true;
        }
        return false;
    }
}
