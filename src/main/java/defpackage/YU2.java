package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class YU2 extends AbstractC3111bV2 {
    public static final PathInterpolator d = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final InterpolatorC4477gc0 e = new InterpolatorC4477gc0();
    public static final DecelerateInterpolator f = new DecelerateInterpolator();

    public static void d(C3378cV2 c3378cV2, View view) {
        ZA0 za0I = i(view);
        if (za0I != null) {
            za0I.b(c3378cV2);
            if (za0I.P == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                d(c3378cV2, viewGroup.getChildAt(i));
            }
        }
    }

    public static void e(View view, WindowInsets windowInsets, boolean z) {
        ZA0 za0I = i(view);
        if (za0I != null) {
            za0I.O = windowInsets;
            if (!z) {
                z = true;
                za0I.R = true;
                za0I.S = true;
                if (za0I.P != 0) {
                    z = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), windowInsets, z);
            }
        }
    }

    public static void f(View view, C7127qV2 c7127qV2) {
        ZA0 za0I = i(view);
        if (za0I != null) {
            C7930tV2 c7930tV2 = za0I.Q;
            C7930tV2.a(c7930tV2, c7127qV2);
            if (c7930tV2.s) {
                c7127qV2 = C7127qV2.b;
            }
            if (za0I.P == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                f(viewGroup.getChildAt(i), c7127qV2);
            }
        }
    }

    public static void g(View view) {
        ZA0 za0I = i(view);
        if (za0I != null) {
            za0I.R = false;
            if (za0I.P == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                g(viewGroup.getChildAt(i));
            }
        }
    }

    public static WindowInsets h(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static ZA0 i(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof XU2) {
            return ((XU2) tag).a;
        }
        return null;
    }
}
