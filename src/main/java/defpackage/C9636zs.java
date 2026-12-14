package defpackage;

/* JADX INFO: renamed from: zs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9636zs {
    public final float a = 40.0f;
    public final float b = 180.0f;
    public float c;

    public final float a(float f) {
        float fH = AbstractC9316yf3.h(f, 0.0f, 1.0f);
        float fH2 = AbstractC9316yf3.h(40.0f / ((fH > this.c ? this.a : this.b) + 40.0f), 0.0f, 1.0f);
        float f2 = this.c;
        float fC = AbstractC6494o8.c(fH, f2, fH2, f2);
        this.c = fC;
        return fC;
    }
}
