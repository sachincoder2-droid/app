package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: renamed from: qV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7127qV2 {
    public static final C7127qV2 b;
    public final C6591oV2 a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            b = C6323nV2.q;
        } else {
            b = C6591oV2.b;
        }
    }

    public C7127qV2(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            this.a = new C6323nV2(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new C5787lV2(this, windowInsets);
        } else if (i >= 28) {
            this.a = new C5519kV2(this, windowInsets);
        } else {
            this.a = new C5251jV2(this, windowInsets);
        }
    }

    public static YA0 a(YA0 ya0, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, ya0.a - i);
        int iMax2 = Math.max(0, ya0.b - i2);
        int iMax3 = Math.max(0, ya0.c - i3);
        int iMax4 = Math.max(0, ya0.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? ya0 : YA0.b(iMax, iMax2, iMax3, iMax4);
    }

    public static C7127qV2 c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C7127qV2 c7127qV2 = new C7127qV2(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = EL2.a;
            C7127qV2 c7127qV2A = AbstractC8962xL2.a(view);
            C6591oV2 c6591oV2 = c7127qV2.a;
            c6591oV2.r(c7127qV2A);
            c6591oV2.d(view.getRootView());
        }
        return c7127qV2;
    }

    public final WindowInsets b() {
        C6591oV2 c6591oV2 = this.a;
        if (c6591oV2 instanceof AbstractC4985iV2) {
            return ((AbstractC4985iV2) c6591oV2).c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7127qV2)) {
            return false;
        }
        return Objects.equals(this.a, ((C7127qV2) obj).a);
    }

    public final int hashCode() {
        C6591oV2 c6591oV2 = this.a;
        if (c6591oV2 == null) {
            return 0;
        }
        return c6591oV2.hashCode();
    }

    public C7127qV2() {
        this.a = new C6591oV2(this);
    }
}
