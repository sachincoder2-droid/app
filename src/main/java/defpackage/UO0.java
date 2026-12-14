package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UO0 {
    public SO0 A;
    public boolean C;
    public final TO0 a;
    public boolean f;
    public int h;
    public int i;
    public long m;
    public long n;
    public long r;
    public int s;
    public boolean u;
    public long v;
    public boolean x;
    public long z;
    public long b = Long.MIN_VALUE;
    public long c = Long.MIN_VALUE;
    public long d = Long.MIN_VALUE;
    public long e = Long.MIN_VALUE;
    public long g = Long.MIN_VALUE;
    public final C8791wi j = new C8791wi();
    public long k = Long.MIN_VALUE;
    public final C8791wi l = new C8791wi();
    public long o = Long.MIN_VALUE;
    public long p = Long.MIN_VALUE;
    public float q = 0.005f;
    public long t = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean y = true;
    public long B = Long.MIN_VALUE;

    public UO0(TO0 to0) {
        this.a = to0;
    }

    public final synchronized String a(long j, long j2) {
        long j3;
        long j4;
        long j5;
        String str;
        int i;
        int i2;
        long j6;
        long j7;
        int i3;
        String str2;
        try {
            j3 = j - this.c;
            long j8 = this.o;
            j4 = -1;
            j5 = j8 == Long.MIN_VALUE ? -1L : j - j8;
            str = (j3 < 10000 || (0 <= j5 && j5 < 10000)) ? "frames" : "silent";
            long j9 = this.k;
            if (j9 != Long.MIN_VALUE) {
                j4 = j - j9;
            }
            i = this.h;
            i2 = this.i;
            j6 = this.z;
            j7 = this.r;
            i3 = this.s;
            if (this.B == Long.MIN_VALUE) {
                str2 = "none";
            } else {
                str2 = this.C ? "wrong" : "stood";
            }
        } catch (Throwable th) {
            throw th;
        }
        return "live=" + str + " since_frame_ms=" + j3 + " since_pong_ms=" + j4 + " since_progress_ms=" + j5 + " queued=" + j2 + " pings=" + i + " pongs=" + i2 + " idle_gap_ms=" + j6 + " voiced_ms=" + j7 + " runs=" + i3 + " st15=" + str2;
    }

    public final SO0 b(int i, long j, long j2, long j3, long j4, String str, long j5) {
        long j6;
        long j7 = j - this.c;
        long j8 = this.k;
        long j9 = j8 == Long.MIN_VALUE ? -1L : j - j8;
        long j10 = this.r;
        int i2 = this.s;
        long j11 = this.t;
        long j12 = j11 == Long.MIN_VALUE ? -1L : j - j11;
        synchronized (this) {
            double d = this.z;
            TO0 to0 = this.a;
            j6 = AbstractC9316yf3.j((long) (d * to0.c), to0.a, to0.b);
        }
        return new SO0(i, j7, j9, j2, j3, j4, j10, i2, j12, j6, str, j5);
    }

    public final synchronized void c(int i, long j) {
        long j2 = this.w;
        if (j2 != Long.MIN_VALUE) {
            j = Math.max(j2, j);
        }
        this.w = j + ((long) (i / 48));
    }

    public final long d(long j) {
        long j2 = this.g;
        if (j2 != Long.MIN_VALUE) {
            long jMax = this.c;
            if (jMax >= j2 && this.x && this.y) {
                long j3 = this.w;
                if (j3 != Long.MIN_VALUE) {
                    jMax = Math.max(jMax, j3 + this.a.f);
                }
                long j4 = j - jMax;
                if (j4 > 0) {
                    this.z = Math.max(this.z, j4);
                }
            }
        }
        this.c = j;
        this.x = false;
        this.y = true;
        this.r = 0L;
        this.s = 0;
        this.t = Long.MIN_VALUE;
        this.v = 0L;
        long j5 = this.B;
        if (j5 == Long.MIN_VALUE || this.C) {
            return -1L;
        }
        this.C = true;
        return AbstractC9316yf3.c(j - j5, 0L);
    }

    public final void e(long j, long j2) {
        long j3;
        boolean z = true;
        C8791wi c8791wi = this.l;
        if (j2 <= 0) {
            j3 = this.m;
            c8791wi.clear();
            this.m = 0L;
            if (this.f) {
                this.f = false;
                this.e = j;
            }
        } else {
            j3 = 0;
            while (this.m > j2 && (!c8791wi.isEmpty())) {
                long jLongValue = ((Number) c8791wi.o()).longValue();
                this.m -= jLongValue;
                j3 += jLongValue;
                if (this.f) {
                    this.f = false;
                    this.e = j;
                }
            }
        }
        long j4 = this.n;
        if (j4 <= 0 || (j3 <= 0 && j2 >= j4)) {
            z = false;
        }
        if (j2 <= 0) {
            if (j4 > 0) {
                this.o = j;
            }
            this.p = Long.MIN_VALUE;
        } else if (z) {
            this.o = j;
            this.p = j;
        } else if (this.p == Long.MIN_VALUE) {
            this.p = j;
        }
        this.n = AbstractC9316yf3.c(j2, 0L);
    }

    public final synchronized void f(long j) {
        h(j);
    }

    public final synchronized void g(long j) {
        this.g = j;
        d(j);
    }

    public final void h(long j) {
        if (j <= 0) {
            return;
        }
        Long lValueOf = Long.valueOf(j);
        C8791wi c8791wi = this.l;
        c8791wi.h(lValueOf);
        this.m += j;
        if (c8791wi.d() > 4096) {
            long j2 = this.m;
            c8791wi.clear();
            c8791wi.h(Long.valueOf(j2));
            this.f = false;
        }
    }
}
