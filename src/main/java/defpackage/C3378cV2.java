package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: cV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3378cV2 {
    public AbstractC3111bV2 a;

    public C3378cV2(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new C2843aV2(AbstractC3490cv1.k(i, interpolator, j));
        } else {
            this.a = new YU2(interpolator, j);
        }
    }
}
