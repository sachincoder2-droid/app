package defpackage;

/* JADX INFO: renamed from: mQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6034mQ1 {
    public final int a;
    public long b;
    public long c;
    public int e;
    public int i;
    public boolean j;
    public long l;
    public long m;
    public boolean n;
    public int o;
    public long d = 2305843009213693951L;
    public long f = Long.MIN_VALUE;
    public long g = Long.MIN_VALUE;
    public long h = 150000000;
    public long k = Long.MIN_VALUE;

    public C6034mQ1(int i) {
        this.a = i;
    }

    public final long a(long j, long j2, boolean z, long j3, long j4, long j5, int i, boolean z2) {
        long j6;
        if (j2 != this.k) {
            this.k = j2;
            this.l = 0L;
            this.m = j5;
            this.n = true;
        }
        long jC = (j + this.c) - j2;
        long j7 = this.d;
        long j8 = ((j7 / 2) * 3) + 2400;
        if (jC < (-(((long) (i < 0 ? 0 : i)) + 2400)) || jC > j8) {
            jC = z2 ? AbstractC9316yf3.c(j7 - ((long) i), 0L) : 0L;
            this.c = (j2 - j) + jC;
            this.e++;
        }
        long j9 = AbstractC9316yf3.j(jC, 0L, this.d) * 1000000000;
        int i2 = this.a;
        long j10 = (j9 / ((long) i2)) + j5;
        long j11 = this.h + j10;
        if (!z) {
            this.j = false;
            return j11;
        }
        if (j4 <= this.f || j3 <= this.g || j5 - j4 > 1000000000 || j4 - j5 > 5000000) {
            this.j = false;
            return j11;
        }
        long j12 = ((((j + this.c) - j3) * 1000000000) / ((long) i2)) + j4;
        boolean z3 = jC < 0 && i > 0;
        if (z3) {
            long j13 = i;
            j6 = (((j13 * 1000000000) / ((long) i2)) + j12) - (j5 + ((AbstractC9316yf3.j(jC + j13, 0L, this.d) * 1000000000) / ((long) i2)));
        } else {
            j6 = j12 - j10;
        }
        if (j6 < 10000000 || j6 > 600000000) {
            this.j = false;
            return j11;
        }
        if (!z3) {
            int i3 = this.i;
            if (i3 != 0) {
                long j14 = this.h;
                j6 = ((j6 - j14) / 8) + j14;
            }
            this.h = j6;
            this.i = i3 + 1;
        }
        this.j = true;
        return j12;
    }
}
