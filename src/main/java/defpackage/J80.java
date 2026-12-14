package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class J80 implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {
    public boolean O;
    public final /* synthetic */ View P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;

    public J80(View view, InterfaceC0035Ai0 interfaceC0035Ai0) {
        this.P = view;
        this.Q = interfaceC0035Ai0;
        view.addOnAttachStateChangeListener(this);
        if (this.O || !view.isAttachedToWindow()) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        this.O = true;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.Q.a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.O) {
            return;
        }
        View view2 = this.P;
        if (view2.isAttachedToWindow()) {
            view2.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.O = true;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        if (this.O) {
            this.P.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.O = false;
        }
    }
}
