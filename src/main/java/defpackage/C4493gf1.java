package defpackage;

/* JADX INFO: renamed from: gf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4493gf1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public C4493gf1(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4493gf1)) {
            return false;
        }
        C4493gf1 c4493gf1 = (C4493gf1) obj;
        return C8427vM.c(this.a, c4493gf1.a) && C8427vM.c(this.b, c4493gf1.b) && C8427vM.c(this.c, c4493gf1.c) && C8427vM.c(this.d, c4493gf1.d) && C8427vM.c(this.e, c4493gf1.e) && C8427vM.c(this.f, c4493gf1.f);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.f) + PU1.b(this.e, PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }
}
