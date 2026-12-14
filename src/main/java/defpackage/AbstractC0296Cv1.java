package defpackage;

import android.graphics.Canvas;

/* JADX INFO: renamed from: Cv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0296Cv1 {
    public final EnumC0400Dv1 a;
    public float b = -1.0f;
    public float c;
    public float d;

    public AbstractC0296Cv1(EnumC0400Dv1 enumC0400Dv1) {
        this.a = enumC0400Dv1;
    }

    public final float a(C9382yv1 c9382yv1, float f) {
        float f2 = c9382yv1.d;
        float f3 = f2 - this.c;
        if (f3 < 0.0f) {
            f3 += 1.0f;
        }
        this.c = f2;
        float f4 = (f3 * f) + this.d;
        float f5 = f4 - ((int) f4);
        if (f5 < 0.0f) {
            f5 += 1.0f;
        }
        this.d = f5;
        return f5;
    }

    public final void b(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1) {
        float f = c9382yv1.c;
        if (f <= 0.0f) {
            return;
        }
        if (f != this.b) {
            this.b = f;
            d(f);
        }
        c(canvas, c9382yv1, c9650zv1);
    }

    public abstract void c(Canvas canvas, C9382yv1 c9382yv1, C9650zv1 c9650zv1);

    public void d(float f) {
    }
}
