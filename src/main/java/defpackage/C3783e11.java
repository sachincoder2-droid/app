package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: e11, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3783e11 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ C3783e11(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                C4051f11 c4051f11 = (C4051f11) this.b;
                c4051f11.g0 = fFloatValue;
                c4051f11.invalidate();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                E91 e91 = (E91) this.b;
                C9382yv1 c9382yv1 = e91.P;
                c9382yv1.d = fFloatValue2;
                if (c9382yv1.e <= 0.02f && c9382yv1.f <= 0.02f) {
                    int i = e91.V;
                    e91.V = i + 1;
                    if ((i & 1) != 0) {
                    }
                }
                e91.invalidate();
                break;
        }
    }
}
