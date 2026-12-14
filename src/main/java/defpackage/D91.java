package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public final class D91 {
    public final Context a;
    public final WindowManager b;
    public View d;
    public E91 e;
    public WindowManager.LayoutParams f;
    public C0508Ew1 g;
    public int h;
    public final C3208br2 c = new C3208br2(new QA0(this, 12));
    public String i = "Maya";
    public EnumC0400Dv1 j = EnumC0400Dv1.T;
    public EnumC1543Ov1 k = EnumC1543Ov1.T;
    public C3752du0 l = C3752du0.e;
    public int m = 190;
    public int n = 190;

    public D91(Context context) {
        this.a = context;
        this.b = (WindowManager) context.getSystemService("window");
    }

    public static void b(WindowManager.LayoutParams layoutParams, int i, int i2) {
        int i3 = layoutParams.x;
        int i4 = i - layoutParams.width;
        if (i4 < 0) {
            i4 = 0;
        }
        layoutParams.x = AbstractC9316yf3.i(i3, 0, i4);
        int i5 = layoutParams.y;
        int i6 = i2 - layoutParams.height;
        if (i6 < 0) {
            i6 = 0;
        }
        layoutParams.y = AbstractC9316yf3.i(i5, 0, i6);
    }

    public final void a() {
        WindowManager.LayoutParams layoutParams;
        View view = this.d;
        if (view == null || (layoutParams = this.f) == null) {
            return;
        }
        C5911ly1 c5911ly1F = f();
        int iIntValue = ((Number) c5911ly1F.O).intValue();
        int iIntValue2 = ((Number) c5911ly1F.P).intValue();
        C5911ly1 c5911ly1D = d();
        int iIntValue3 = ((Number) c5911ly1D.O).intValue();
        int iIntValue4 = ((Number) c5911ly1D.P).intValue();
        layoutParams.x = ((layoutParams.width - iIntValue) / 2) + layoutParams.x;
        layoutParams.y = ((layoutParams.height - iIntValue2) / 2) + layoutParams.y;
        layoutParams.width = iIntValue;
        layoutParams.height = iIntValue2;
        b(layoutParams, iIntValue3, iIntValue4);
        try {
            this.b.updateViewLayout(view, layoutParams);
            ((SharedPreferences) this.c.getValue()).edit().putInt("orb_x", layoutParams.x).putInt("orb_y", layoutParams.y).apply();
        } catch (Exception unused) {
        }
    }

    public final void c() {
        C0508Ew1 c0508Ew1 = this.g;
        if (c0508Ew1 != null) {
            c0508Ew1.b();
        }
        this.e = null;
        View view = this.d;
        if (view != null) {
            try {
                this.b.removeView(view);
            } catch (Exception unused) {
            }
        }
        this.d = null;
        this.f = null;
    }

    public final C5911ly1 d() {
        int i = Build.VERSION.SDK_INT;
        WindowManager windowManager = this.b;
        if (i >= 30) {
            Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
            return new C5911ly1(Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height()));
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getRealSize(point);
        return new C5911ly1(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public final void e(int i, String str) {
        View view;
        if (this.d == null) {
            Context context = this.a;
            if (Settings.canDrawOverlays(context)) {
                this.h = i;
                this.i = str;
                C0508Ew1 c0508Ew1 = this.g;
                if (c0508Ew1 != null) {
                    view = c0508Ew1.e;
                    this.e = null;
                } else {
                    E91 e91 = new E91(context);
                    e91.setAccent(i);
                    e91.setTitle(str);
                    e91.setStyle(this.j);
                    e91.setTheme(this.k);
                    e91.setHudLook(this.l);
                    this.e = e91;
                    view = e91;
                }
                C5911ly1 c5911ly1F = f();
                int iIntValue = ((Number) c5911ly1F.O).intValue();
                int iIntValue2 = ((Number) c5911ly1F.P).intValue();
                C5911ly1 c5911ly1D = d();
                int iIntValue3 = ((Number) c5911ly1D.O).intValue();
                int iIntValue4 = ((Number) c5911ly1D.P).intValue();
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iIntValue, iIntValue2, 2038, 264, -3);
                layoutParams.gravity = 8388659;
                C3208br2 c3208br2 = this.c;
                layoutParams.x = ((SharedPreferences) c3208br2.getValue()).getInt("orb_x", (iIntValue3 - iIntValue) / 2);
                layoutParams.y = ((SharedPreferences) c3208br2.getValue()).getInt("orb_y", (iIntValue4 - iIntValue2) / 2);
                b(layoutParams, iIntValue3, iIntValue4);
                view.setOnTouchListener(new C91(this, view, layoutParams));
                try {
                    this.b.addView(view, layoutParams);
                    this.d = view;
                    this.f = layoutParams;
                    if (c0508Ew1 != null && !c0508Ew1.n) {
                        c0508Ew1.n = true;
                        c0508Ew1.c.g();
                        c0508Ew1.j.post(c0508Ew1.o);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public final C5911ly1 f() {
        float f = this.a.getResources().getDisplayMetrics().density;
        if (this.g != null) {
            int i = (int) (this.n * f);
            return new C5911ly1(Integer.valueOf(i), Integer.valueOf((int) (i * 1.8181819f)));
        }
        int i2 = (int) (this.m * f);
        return new C5911ly1(Integer.valueOf(i2), Integer.valueOf(i2));
    }
}
