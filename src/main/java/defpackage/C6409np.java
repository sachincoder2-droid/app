package defpackage;

/* JADX INFO: renamed from: np, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6409np {
    public float a;
    public float b;
    public boolean c;

    public final float a(float f) {
        float fSqrt = (float) Math.sqrt(this.b);
        if (fSqrt < 1.0E-4f) {
            return 0.0f;
        }
        return AbstractC9316yf3.h((f - this.a) / fSqrt, -3.0f, 3.0f);
    }
}
