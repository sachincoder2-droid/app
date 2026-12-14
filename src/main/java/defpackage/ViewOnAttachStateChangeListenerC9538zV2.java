package defpackage;

import android.view.View;

/* JADX INFO: renamed from: zV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC9538zV2 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View O;
    public final /* synthetic */ HO1 P;

    public ViewOnAttachStateChangeListenerC9538zV2(View view, HO1 ho1) {
        this.O = view;
        this.P = ho1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.O.removeOnAttachStateChangeListener(this);
        this.P.t();
    }
}
