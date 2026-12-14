package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: renamed from: iV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4985iV2 extends C6591oV2 {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public YA0[] d;
    public YA0 e;
    public C7127qV2 f;
    public YA0 g;

    public AbstractC4985iV2(C7127qV2 c7127qV2, WindowInsets windowInsets) {
        super(c7127qV2);
        this.e = null;
        this.c = windowInsets;
    }

    private YA0 t(int i2, boolean z) {
        YA0 ya0A = YA0.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                ya0A = YA0.a(ya0A, u(i3, z));
            }
        }
        return ya0A;
    }

    private YA0 v() {
        C7127qV2 c7127qV2 = this.f;
        return c7127qV2 != null ? c7127qV2.a.i() : YA0.e;
    }

    private YA0 w(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            y();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return YA0.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                e.getMessage();
            }
        }
        return null;
    }

    private static void y() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
        h = true;
    }

    @Override // defpackage.C6591oV2
    public void d(View view) {
        YA0 ya0W = w(view);
        if (ya0W == null) {
            ya0W = YA0.e;
        }
        z(ya0W);
    }

    @Override // defpackage.C6591oV2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((AbstractC4985iV2) obj).g);
        }
        return false;
    }

    @Override // defpackage.C6591oV2
    public YA0 f(int i2) {
        return t(i2, false);
    }

    @Override // defpackage.C6591oV2
    public YA0 g(int i2) {
        return t(i2, true);
    }

    @Override // defpackage.C6591oV2
    public final YA0 k() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = YA0.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.C6591oV2
    public C7127qV2 m(int i2, int i3, int i4, int i5) {
        AbstractC4717hV2 c4181fV2;
        C7127qV2 c7127qV2C = C7127qV2.c(null, this.c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            c4181fV2 = new C4449gV2(c7127qV2C);
        } else {
            c4181fV2 = i6 >= 29 ? new C4181fV2(c7127qV2C) : new C3913eV2(c7127qV2C);
        }
        c4181fV2.g(C7127qV2.a(k(), i2, i3, i4, i5));
        c4181fV2.e(C7127qV2.a(i(), i2, i3, i4, i5));
        return c4181fV2.b();
    }

    @Override // defpackage.C6591oV2
    public boolean o() {
        return this.c.isRound();
    }

    @Override // defpackage.C6591oV2
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0 && !x(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.C6591oV2
    public void q(YA0[] ya0Arr) {
        this.d = ya0Arr;
    }

    @Override // defpackage.C6591oV2
    public void r(C7127qV2 c7127qV2) {
        this.f = c7127qV2;
    }

    public YA0 u(int i2, boolean z) {
        YA0 ya0I;
        int i3;
        if (i2 == 1) {
            return z ? YA0.b(0, Math.max(v().b, k().b), 0, 0) : YA0.b(0, k().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                YA0 ya0V = v();
                YA0 ya0I2 = i();
                return YA0.b(Math.max(ya0V.a, ya0I2.a), 0, Math.max(ya0V.c, ya0I2.c), Math.max(ya0V.d, ya0I2.d));
            }
            YA0 ya0K = k();
            C7127qV2 c7127qV2 = this.f;
            ya0I = c7127qV2 != null ? c7127qV2.a.i() : null;
            int iMin = ya0K.d;
            if (ya0I != null) {
                iMin = Math.min(iMin, ya0I.d);
            }
            return YA0.b(ya0K.a, 0, ya0K.c, iMin);
        }
        YA0 ya0 = YA0.e;
        if (i2 == 8) {
            YA0[] ya0Arr = this.d;
            ya0I = ya0Arr != null ? ya0Arr[3] : null;
            if (ya0I != null) {
                return ya0I;
            }
            YA0 ya0K2 = k();
            YA0 ya0V2 = v();
            int i4 = ya0K2.d;
            if (i4 > ya0V2.d) {
                return YA0.b(0, 0, 0, i4);
            }
            YA0 ya1 = this.g;
            return (ya1 == null || ya1.equals(ya0) || (i3 = this.g.d) <= ya0V2.d) ? ya0 : YA0.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return j();
        }
        if (i2 == 32) {
            return h();
        }
        if (i2 == 64) {
            return l();
        }
        if (i2 != 128) {
            return ya0;
        }
        C7127qV2 c7127qV3 = this.f;
        C6455o00 c6455o00E = c7127qV3 != null ? c7127qV3.a.e() : e();
        if (c6455o00E == null) {
            return ya0;
        }
        int i5 = Build.VERSION.SDK_INT;
        return YA0.b(i5 >= 28 ? AbstractC5919m00.d(c6455o00E.a) : 0, i5 >= 28 ? AbstractC5919m00.f(c6455o00E.a) : 0, i5 >= 28 ? AbstractC5919m00.e(c6455o00E.a) : 0, i5 >= 28 ? AbstractC5919m00.c(c6455o00E.a) : 0);
    }

    public boolean x(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !u(i2, false).equals(YA0.e);
    }

    public void z(YA0 ya0) {
        this.g = ya0;
    }
}
