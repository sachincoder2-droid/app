package defpackage;

/* JADX INFO: renamed from: mz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6183mz1 {
    public final float a = -10.0f;
    public final int b = 450;
    public final float c = -20.0f;
    public final int d = 3;
    public final int e = 100;
    public final float f = -36.0f;
    public final int g = 250;
    public final float h = -24.0f;
    public final int i = 250;
    public final float j = -8.0f;
    public final float k = -24.0f;
    public long l = -2305843009213693952L;
    public long m = -2305843009213693952L;

    public static final int a(float f, String str, long j, int i, int i2, float f2) {
        if (Float.isNaN(f) || f >= f2) {
            return ((str.equals("0") || j >= ((long) i)) && (!str.equals("0") || j >= ((long) i2))) ? 1 : 3;
        }
        return 2;
    }

    public final long b(long j) {
        long j2 = this.m;
        if (j2 == -2305843009213693952L || j - j2 > this.e) {
            return 0L;
        }
        return (j - this.l) + 10;
    }
}
