package defpackage;

/* JADX INFO: renamed from: pQ1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6838pQ1 {
    public final int a;
    public final C6034mQ1 c;
    public long f;
    public long h;
    public long i;
    public int j;
    public int l;
    public boolean n;
    public final long b = 450000000;
    public final C6570oQ1 d = new C6570oQ1(36000);
    public long e = -2305843009213693952L;
    public long g = -2305843009213693952L;
    public long k = -2305843009213693952L;
    public long m = -2305843009213693952L;

    public C6838pQ1(int i) {
        this.a = i;
        this.c = new C6034mQ1(i);
    }

    public final void a(long j, long j2) {
        long j3 = this.e;
        if (j3 == -2305843009213693952L) {
            this.f = j2;
            this.g = -2305843009213693952L;
        }
        if (j3 == -2305843009213693952L || j < j3) {
            this.e = j;
        }
        this.h = this.i;
    }

    public final boolean b(long j, long j2) {
        long j3 = this.m;
        if (j3 != -2305843009213693952L) {
            if (j2 == j3) {
                return false;
            }
            this.m = -2305843009213693952L;
            this.f = j;
        }
        return j - this.f >= this.b;
    }

    public final void c(long j, long j2, boolean z, C4153fO2 c4153fO2) {
        C5911ly1 c5911ly1;
        long j3 = this.e;
        this.e = -2305843009213693952L;
        this.m = -2305843009213693952L;
        boolean z2 = this.n;
        this.n = false;
        if (z) {
            long j4 = this.g;
            if (j4 != -2305843009213693952L && !z2) {
                long j5 = (j2 - (((j - j3) * 1000000000) / ((long) this.a))) - j4;
                this.k = j5;
                if (-100000000 <= j5 && j5 < 600000001) {
                    int i = this.j;
                    if (i != 0) {
                        long j6 = this.i;
                        j5 = ((j5 - j6) / ((long) 4)) + j6;
                    }
                    this.i = j5;
                    this.j = i + 1;
                }
            }
            this.h = 0L;
        } else {
            this.l++;
        }
        long j7 = this.c.b;
        C6570oQ1 c6570oQ1 = this.d;
        long jMax = Math.max(j3, c6570oQ1.P);
        long jMin = Math.min(j7, c6570oQ1.Q);
        if (jMin <= jMax) {
            c5911ly1 = null;
        } else {
            byte[] bArr = new byte[(int) ((jMin - jMax) * ((long) 2))];
            long j8 = jMax;
            int i2 = 0;
            while (j8 < jMin) {
                int i3 = c6570oQ1.O;
                int i4 = (int) (j8 % ((long) i3));
                int iMin = (int) Math.min(jMin - j8, i3 - i4);
                int i5 = iMin * 2;
                System.arraycopy((byte[]) c6570oQ1.R, i4 * 2, bArr, i2, i5);
                j8 += (long) iMin;
                i2 += i5;
            }
            c5911ly1 = new C5911ly1(Long.valueOf(jMax), bArr);
        }
        if (c5911ly1 == null) {
            return;
        }
        long jLongValue = ((Number) c5911ly1.O).longValue();
        byte[] bArr2 = (byte[]) c5911ly1.P;
        int i6 = 0;
        while (i6 < bArr2.length) {
            int iMin2 = Math.min(1920, bArr2.length - i6);
            long j9 = ((((((long) (i6 / 2)) + jLongValue) - j) * 1000000000) / ((long) this.a)) + j2;
            AO2 ao2 = c4153fO2.O;
            if (!ao2.a1) {
                try {
                    try {
                        ao2.k1.h(bArr2, i6, iMin2, ao2.O0, j9);
                    } catch (Throwable th) {
                        th = th;
                        ao2.p("detector", th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            i6 += iMin2;
        }
    }
}
