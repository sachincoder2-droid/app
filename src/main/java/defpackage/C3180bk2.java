package defpackage;

/* JADX INFO: renamed from: bk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3180bk2 {
    public boolean a;
    public long b;
    public long c;
    public float d;
    public long e;
    public float f;
    public float g;

    public final void a(float f) {
        float f2 = this.d;
        this.d = AbstractC9316yf3.h(f < f2 ? AbstractC6494o8.c(f, f2, 0.25f, f2) : AbstractC6494o8.c(f, f2, 0.02f, f2), 0.002f, 0.08f);
    }

    public final boolean b(float f, long j, boolean z) {
        float fMin = Math.min(this.f, f);
        float fMax = Math.max(this.g, f);
        if (!z) {
            long j2 = this.e;
            if (j2 != 0 && fMax <= 1.6f * fMin) {
                this.f = fMin;
                this.g = fMax;
                long j3 = j2 + j;
                this.e = j3;
                return j3 >= 3000;
            }
        }
        this.e = j;
        this.f = f;
        this.g = f;
        return false;
    }
}
