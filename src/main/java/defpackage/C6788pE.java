package defpackage;

/* JADX INFO: renamed from: pE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6788pE {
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

    public C6788pE(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C6788pE)) {
            return false;
        }
        C6788pE c6788pE = (C6788pE) obj;
        return C8427vM.c(this.a, c6788pE.a) && C8427vM.c(this.b, c6788pE.b) && C8427vM.c(this.c, c6788pE.c) && C8427vM.c(this.d, c6788pE.d) && C8427vM.c(this.e, c6788pE.e) && C8427vM.c(this.f, c6788pE.f) && C8427vM.c(this.g, c6788pE.g) && C8427vM.c(this.h, c6788pE.h) && C8427vM.c(this.i, c6788pE.i) && C8427vM.c(this.j, c6788pE.j) && C8427vM.c(this.k, c6788pE.k) && C8427vM.c(this.l, c6788pE.l);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.l) + PU1.b(this.k, PU1.b(this.j, PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
