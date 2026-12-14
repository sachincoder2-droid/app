package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class XU2 implements View.OnApplyWindowInsetsListener {
    public final ZA0 a;
    public C7127qV2 b;

    public XU2(View view, ZA0 za0) {
        C7127qV2 c7127qV2B;
        this.a = za0;
        Field field = EL2.a;
        C7127qV2 c7127qV2A = AbstractC8962xL2.a(view);
        if (c7127qV2A != null) {
            int i = Build.VERSION.SDK_INT;
            c7127qV2B = (i >= 30 ? new C4449gV2(c7127qV2A) : i >= 29 ? new C4181fV2(c7127qV2A) : new C3913eV2(c7127qV2A)).b();
        } else {
            c7127qV2B = null;
        }
        this.b = c7127qV2B;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        C6591oV2 c6591oV2;
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = C7127qV2.c(view, windowInsets);
            return YU2.h(view, windowInsets);
        }
        C7127qV2 c7127qV2C = C7127qV2.c(view, windowInsets);
        if (this.b == null) {
            Field field = EL2.a;
            this.b = AbstractC8962xL2.a(view);
        }
        if (this.b == null) {
            this.b = c7127qV2C;
            return YU2.h(view, windowInsets);
        }
        ZA0 za0I = YU2.i(view);
        if (za0I != null && Objects.equals(za0I.O, windowInsets)) {
            return YU2.h(view, windowInsets);
        }
        C7127qV2 c7127qV2 = this.b;
        int i = 1;
        int i2 = 0;
        while (true) {
            c6591oV2 = c7127qV2C.a;
            if (i > 256) {
                break;
            }
            if (!c6591oV2.f(i).equals(c7127qV2.a.f(i))) {
                i2 |= i;
            }
            i <<= 1;
        }
        if (i2 == 0) {
            return YU2.h(view, windowInsets);
        }
        C7127qV2 c7127qV3 = this.b;
        if ((i2 & 8) != 0) {
            interpolator = c6591oV2.f(8).d > c7127qV3.a.f(8).d ? YU2.d : YU2.e;
        } else {
            interpolator = YU2.f;
        }
        C3378cV2 c3378cV2 = new C3378cV2(i2, interpolator, 160L);
        c3378cV2.a.c(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c3378cV2.a.a());
        YA0 ya0F = c6591oV2.f(i2);
        YA0 ya0F2 = c7127qV3.a.f(i2);
        int iMin = Math.min(ya0F.a, ya0F2.a);
        int i3 = ya0F.b;
        int i4 = ya0F2.b;
        int iMin2 = Math.min(i3, i4);
        int i5 = ya0F.c;
        int i6 = ya0F2.c;
        int iMin3 = Math.min(i5, i6);
        int i7 = ya0F.d;
        int i8 = i2;
        int i9 = ya0F2.d;
        NY ny = new NY(20, YA0.b(iMin, iMin2, iMin3, Math.min(i7, i9)), YA0.b(Math.max(ya0F.a, ya0F2.a), Math.max(i3, i4), Math.max(i5, i6), Math.max(i7, i9)));
        YU2.e(view, windowInsets, false);
        duration.addUpdateListener(new VU2(c3378cV2, c7127qV2C, c7127qV3, i8, view));
        duration.addListener(new WU2(c3378cV2, view));
        RunnableC2218Vi0 runnableC2218Vi0 = new RunnableC2218Vi0(view, c3378cV2, ny, duration);
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0496Et1 viewTreeObserverOnPreDrawListenerC0496Et1 = new ViewTreeObserverOnPreDrawListenerC0496Et1(view, runnableC2218Vi0);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0496Et1);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0496Et1);
        this.b = c7127qV2C;
        return YU2.h(view, windowInsets);
    }
}
