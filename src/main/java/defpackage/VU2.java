package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class VU2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ C3378cV2 a;
    public final /* synthetic */ C7127qV2 b;
    public final /* synthetic */ C7127qV2 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public VU2(C3378cV2 c3378cV2, C7127qV2 c7127qV2, C7127qV2 c7127qV3, int i, View view) {
        this.a = c3378cV2;
        this.b = c7127qV2;
        this.c = c7127qV3;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        AbstractC4717hV2 c4181fV2;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        C3378cV2 c3378cV2 = this.a;
        c3378cV2.a.c(animatedFraction);
        float fB = c3378cV2.a.b();
        PathInterpolator pathInterpolator = YU2.d;
        int i = Build.VERSION.SDK_INT;
        C7127qV2 c7127qV2 = this.b;
        if (i >= 30) {
            c4181fV2 = new C4449gV2(c7127qV2);
        } else {
            c4181fV2 = i >= 29 ? new C4181fV2(c7127qV2) : new C3913eV2(c7127qV2);
        }
        int i2 = 1;
        while (i2 <= 256) {
            if ((this.d & i2) == 0) {
                c4181fV2.c(i2, c7127qV2.a.f(i2));
            } else {
                YA0 ya0F = c7127qV2.a.f(i2);
                YA0 ya0F2 = this.c.a.f(i2);
                float f = 1.0f - fB;
                c4181fV2.c(i2, C7127qV2.a(ya0F, (int) (((double) ((ya0F.a - ya0F2.a) * f)) + 0.5d), (int) (((double) ((ya0F.b - ya0F2.b) * f)) + 0.5d), (int) (((double) ((ya0F.c - ya0F2.c) * f)) + 0.5d), (int) (((double) ((ya0F.d - ya0F2.d) * f)) + 0.5d)));
            }
            i2 <<= 1;
            fB = fB;
            c3378cV2 = c3378cV2;
        }
        C7127qV2 c7127qV2B = c4181fV2.b();
        Collections.singletonList(c3378cV2);
        YU2.f(this.e, c7127qV2B);
    }
}
