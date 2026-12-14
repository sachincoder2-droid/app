package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: renamed from: xL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8962xL2 {
    public static C7127qV2 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        C7127qV2 c7127qV2C = C7127qV2.c(null, rootWindowInsets);
        C6591oV2 c6591oV2 = c7127qV2C.a;
        c6591oV2.r(c7127qV2C);
        c6591oV2.d(view.getRootView());
        return c7127qV2C;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void d(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
