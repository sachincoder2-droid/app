package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: bV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3111bV2 {
    public float a;
    public final Interpolator b;
    public final long c;

    public AbstractC3111bV2(Interpolator interpolator, long j) {
        this.b = interpolator;
        this.c = j;
    }

    public long a() {
        return this.c;
    }

    public float b() {
        Interpolator interpolator = this.b;
        return interpolator != null ? interpolator.getInterpolation(this.a) : this.a;
    }

    public void c(float f) {
        this.a = f;
    }
}
