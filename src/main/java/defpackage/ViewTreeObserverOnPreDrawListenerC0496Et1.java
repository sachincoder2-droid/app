package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: Et1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC0496Et1 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View O;
    public ViewTreeObserver P;
    public final Runnable Q;

    public ViewTreeObserverOnPreDrawListenerC0496Et1(View view, Runnable runnable) {
        this.O = view;
        this.P = view.getViewTreeObserver();
        this.Q = runnable;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.P.isAlive();
        View view = this.O;
        if (zIsAlive) {
            this.P.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.Q.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.P = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.P.isAlive();
        View view2 = this.O;
        if (zIsAlive) {
            this.P.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
