package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: renamed from: aV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2843aV2 extends AbstractC3111bV2 {
    public final WindowInsetsAnimation d;

    public C2843aV2(WindowInsetsAnimation windowInsetsAnimation) {
        super(null, 0L);
        this.d = windowInsetsAnimation;
    }

    @Override // defpackage.AbstractC3111bV2
    public final long a() {
        return this.d.getDurationMillis();
    }

    @Override // defpackage.AbstractC3111bV2
    public final float b() {
        return this.d.getInterpolatedFraction();
    }

    @Override // defpackage.AbstractC3111bV2
    public final void c(float f) {
        this.d.setFraction(f);
    }
}
