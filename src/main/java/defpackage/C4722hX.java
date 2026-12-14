package defpackage;

/* JADX INFO: renamed from: hX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4722hX {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public C4722hX(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4722hX)) {
            return false;
        }
        C4722hX c4722hX = (C4722hX) obj;
        if (C8427vM.c(this.a, c4722hX.a) && C8427vM.c(this.b, c4722hX.b) && C8427vM.c(this.c, c4722hX.c) && C8427vM.c(this.d, c4722hX.d) && C8427vM.c(this.e, c4722hX.e) && C8427vM.c(this.f, c4722hX.f) && C8427vM.c(this.g, c4722hX.g)) {
            return C8427vM.c(this.h, c4722hX.h);
        }
        return false;
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.h) + PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }
}
