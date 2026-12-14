package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class J22 {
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

    public J22(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof J22)) {
            return false;
        }
        J22 j22 = (J22) obj;
        return C8427vM.c(this.a, j22.a) && C8427vM.c(this.b, j22.b) && C8427vM.c(this.c, j22.c) && C8427vM.c(this.d, j22.d) && C8427vM.c(this.e, j22.e) && C8427vM.c(this.f, j22.f) && C8427vM.c(this.g, j22.g) && C8427vM.c(this.h, j22.h) && C8427vM.c(this.i, j22.i) && C8427vM.c(this.j, j22.j) && C8427vM.c(this.k, j22.k) && C8427vM.c(this.l, j22.l) && C8427vM.c(this.m, j22.m);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.m) + PU1.b(this.l, PU1.b(this.k, PU1.b(this.j, PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
