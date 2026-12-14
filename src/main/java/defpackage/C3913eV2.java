package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: eV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3913eV2 extends AbstractC4717hV2 {
    public static Field e = null;
    public static boolean f = false;
    public static Constructor g = null;
    public static boolean h = false;
    public WindowInsets c;
    public YA0 d;

    public C3913eV2() {
        this.c = i();
    }

    private static WindowInsets i() {
        if (!f) {
            try {
                e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException unused2) {
            }
        }
        if (!h) {
            try {
                g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException unused3) {
            }
            h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException unused4) {
            }
        }
        return null;
    }

    @Override // defpackage.AbstractC4717hV2
    public C7127qV2 b() {
        a();
        C7127qV2 c7127qV2C = C7127qV2.c(null, this.c);
        YA0[] ya0Arr = this.b;
        C6591oV2 c6591oV2 = c7127qV2C.a;
        c6591oV2.q(ya0Arr);
        c6591oV2.s(this.d);
        return c7127qV2C;
    }

    @Override // defpackage.AbstractC4717hV2
    public void e(YA0 ya0) {
        this.d = ya0;
    }

    @Override // defpackage.AbstractC4717hV2
    public void g(YA0 ya0) {
        WindowInsets windowInsets = this.c;
        if (windowInsets != null) {
            this.c = windowInsets.replaceSystemWindowInsets(ya0.a, ya0.b, ya0.c, ya0.d);
        }
    }

    public C3913eV2(C7127qV2 c7127qV2) {
        super(c7127qV2);
        this.c = c7127qV2.b();
    }
}
