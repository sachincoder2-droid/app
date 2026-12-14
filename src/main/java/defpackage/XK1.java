package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class XK1 {
    public Size a;
    public final FrameLayout b;
    public final C6809pJ0 c;
    public boolean d = false;

    public XK1(FrameLayout frameLayout, C6809pJ0 c6809pJ0) {
        this.b = frameLayout;
        this.c = c6809pJ0;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(C1105Kp2 c1105Kp2, C8379vA c8379vA);

    public final void f() {
        View viewA = a();
        if (viewA == null || !this.d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        C6809pJ0 c6809pJ0 = this.c;
        c6809pJ0.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            size.toString();
            return;
        }
        if (c6809pJ0.h()) {
            if (viewA instanceof TextureView) {
                ((TextureView) viewA).setTransform(c6809pJ0.f());
            } else {
                Display display = viewA.getDisplay();
                if (!c6809pJ0.d || display == null || display.getRotation() != c6809pJ0.b) {
                }
                boolean z = c6809pJ0.d;
                if (!z) {
                    if ((!z ? c6809pJ0.a : -Xf3.d(c6809pJ0.b)) != 0) {
                    }
                }
            }
            RectF rectFG = c6809pJ0.g(size, layoutDirection);
            viewA.setPivotX(0.0f);
            viewA.setPivotY(0.0f);
            viewA.setScaleX(rectFG.width() / ((Size) c6809pJ0.e).getWidth());
            viewA.setScaleY(rectFG.height() / ((Size) c6809pJ0.e).getHeight());
            viewA.setTranslationX(rectFG.left - viewA.getLeft());
            viewA.setTranslationY(rectFG.top - viewA.getTop());
        }
    }

    public abstract InterfaceFutureC7364rO0 g();
}
