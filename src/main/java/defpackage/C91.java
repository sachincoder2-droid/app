package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class C91 implements View.OnTouchListener {
    public final View O;
    public final WindowManager.LayoutParams P;
    public final int Q;
    public int R;
    public int S;
    public float T;
    public float U;
    public boolean V;
    public final /* synthetic */ D91 W;

    public C91(D91 d91, View view, WindowManager.LayoutParams layoutParams) {
        this.W = d91;
        this.O = view;
        this.P = layoutParams;
        this.Q = ViewConfiguration.get(d91.a).getScaledTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        WindowManager.LayoutParams layoutParams = this.P;
        if (action == 0) {
            this.R = layoutParams.x;
            this.S = layoutParams.y;
            this.T = motionEvent.getRawX();
            this.U = motionEvent.getRawY();
            this.V = false;
            return true;
        }
        View view2 = this.O;
        D91 d91 = this.W;
        if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX() - this.T;
                float rawY = motionEvent.getRawY() - this.U;
                if (!this.V) {
                    float fAbs = Math.abs(rawX);
                    float f = this.Q;
                    if (fAbs > f || Math.abs(rawY) > f) {
                        this.V = true;
                    }
                }
                if (this.V) {
                    C5911ly1 c5911ly1D = d91.d();
                    int iIntValue = ((Number) c5911ly1D.O).intValue();
                    int iIntValue2 = ((Number) c5911ly1D.P).intValue();
                    layoutParams.x = this.R + ((int) rawX);
                    layoutParams.y = this.S + ((int) rawY);
                    D91.b(layoutParams, iIntValue, iIntValue2);
                    try {
                        d91.b.updateViewLayout(view2, layoutParams);
                    } catch (Exception unused) {
                    }
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (this.V) {
            ((SharedPreferences) d91.c.getValue()).edit().putInt("orb_x", layoutParams.x).putInt("orb_y", layoutParams.y).apply();
        } else if (motionEvent.getAction() == 1) {
            view2.performClick();
            C0508Ew1 c0508Ew1 = d91.g;
            if (c0508Ew1 != null) {
                c0508Ew1.f.v = true;
            }
            GD0 gd0 = MayaForegroundService.T5;
            Context context = d91.a;
            context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.TOGGLE_MIC"));
        }
        return true;
    }
}
