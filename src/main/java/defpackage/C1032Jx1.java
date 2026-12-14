package defpackage;

/* JADX INFO: renamed from: Jx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1032Jx1 {
    public double a;
    public double b;
    public double c;
    public boolean d;
    public int e;

    public static double a(double d, double d2) {
        return ((d2 - d) * (d2 > d ? 0.6d : 0.25d)) + d;
    }

    public final long b(long j, long j2) {
        return Math.round((((j2 < 300 ? this.a : this.b) * 1.2d) - 1.0d) * j) - Math.max(0L, j2);
    }
}
