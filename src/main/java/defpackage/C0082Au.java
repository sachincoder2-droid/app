package defpackage;

/* JADX INFO: renamed from: Au, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0082Au {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C0082Au(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final C0082Au a(long j, long j2, long j3, long j4) {
        return new C0082Au(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0082Au)) {
            return false;
        }
        C0082Au c0082Au = (C0082Au) obj;
        return C8427vM.c(this.a, c0082Au.a) && C8427vM.c(this.b, c0082Au.b) && C8427vM.c(this.c, c0082Au.c) && C8427vM.c(this.d, c0082Au.d);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
