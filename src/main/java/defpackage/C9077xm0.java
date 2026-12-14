package defpackage;

import android.content.Context;
import android.widget.EdgeEffect;

/* JADX INFO: renamed from: xm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9077xm0 extends EdgeEffect {
    public final float a;
    public float b;

    public C9077xm0(Context context) {
        super(context);
        this.a = X93.a(context).O * 1;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i) {
        this.b = 0.0f;
        super.onAbsorb(i);
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f2) {
        this.b = 0.0f;
        super.onPull(f, f2);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        this.b = 0.0f;
        super.onRelease();
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        this.b = 0.0f;
        super.onPull(f);
    }
}
