package defpackage;

/* JADX INFO: renamed from: Ok0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1498Ok0 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;

    public C1498Ok0(float f, int i) {
        this.a = i;
        float f2 = 0.055f * f;
        this.b = f2;
        float f3 = f - (2 * f2);
        this.c = f3;
        this.d = f3 / 3031040.0f;
    }

    public final long a(long j, long j2) {
        C5911ly1 c5911ly1 = this.a == 1 ? new C5911ly1(Long.valueOf(3031040 - j), Long.valueOf(3031040 - j2)) : new C5911ly1(Long.valueOf(j), Long.valueOf(j2));
        long jLongValue = ((Number) c5911ly1.O).longValue();
        long jLongValue2 = ((Number) c5911ly1.P).longValue();
        float f = this.d;
        float f2 = this.b;
        return R73.a((jLongValue * f) + f2, ((3031040 - jLongValue2) * f) + f2);
    }

    public final long b(double d, double d2) {
        float f = this.d;
        float f2 = this.b;
        return R73.a(((float) (d * ((double) f))) + f2, f2 + ((float) ((3031040 - d2) * ((double) f))));
    }

    public final C5911ly1 c(long j) {
        float fE = C1935Sp1.e(j);
        float f = this.b;
        float f2 = this.d;
        return new C5911ly1(Double.valueOf((fE - f) / f2), Double.valueOf(3031040 - ((C1935Sp1.f(j) - f) / f2)));
    }
}
