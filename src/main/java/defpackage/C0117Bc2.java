package defpackage;

/* JADX INFO: renamed from: Bc2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0117Bc2 {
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

    public C0117Bc2(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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
    }

    public final long a(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.b : this.d;
        }
        return z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0117Bc2)) {
            return false;
        }
        C0117Bc2 c0117Bc2 = (C0117Bc2) obj;
        return C8427vM.c(this.a, c0117Bc2.a) && C8427vM.c(this.b, c0117Bc2.b) && C8427vM.c(this.c, c0117Bc2.c) && C8427vM.c(this.d, c0117Bc2.d) && C8427vM.c(this.e, c0117Bc2.e) && C8427vM.c(this.f, c0117Bc2.f) && C8427vM.c(this.g, c0117Bc2.g) && C8427vM.c(this.h, c0117Bc2.h) && C8427vM.c(this.i, c0117Bc2.i) && C8427vM.c(this.j, c0117Bc2.j);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.j) + PU1.b(this.i, PU1.b(this.h, PU1.b(this.g, PU1.b(this.f, PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
