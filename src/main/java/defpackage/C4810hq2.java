package defpackage;

/* JADX INFO: renamed from: hq2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4810hq2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;

    public C4810hq2(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
        this.n = j14;
        this.o = j15;
        this.p = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4810hq2)) {
            return false;
        }
        C4810hq2 c4810hq2 = (C4810hq2) obj;
        return C8427vM.c(this.a, c4810hq2.a) && C8427vM.c(this.b, c4810hq2.b) && C8427vM.c(this.c, c4810hq2.c) && C8427vM.c(this.d, c4810hq2.d) && C8427vM.c(this.e, c4810hq2.e) && C8427vM.c(this.f, c4810hq2.f) && C8427vM.c(this.g, c4810hq2.g) && C8427vM.c(this.h, c4810hq2.h) && C8427vM.c(this.i, c4810hq2.i) && C8427vM.c(this.j, c4810hq2.j) && C8427vM.c(this.k, c4810hq2.k) && C8427vM.c(this.l, c4810hq2.l) && C8427vM.c(this.m, c4810hq2.m) && C8427vM.c(this.n, c4810hq2.n) && C8427vM.c(this.o, c4810hq2.o) && C8427vM.c(this.p, c4810hq2.p);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.p) + PU1.b(this.o, PU1.b(this.n, PU1.b(this.m, PU1.b(this.l, PU1.b(this.k, PU1.b(this.j, PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
