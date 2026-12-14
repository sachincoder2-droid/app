package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class WU2 extends AnimatorListenerAdapter {
    public final /* synthetic */ C3378cV2 a;
    public final /* synthetic */ View b;

    public WU2(C3378cV2 c3378cV2, View view) {
        this.a = c3378cV2;
        this.b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C3378cV2 c3378cV2 = this.a;
        c3378cV2.a.c(1.0f);
        YU2.d(c3378cV2, this.b);
    }
}
