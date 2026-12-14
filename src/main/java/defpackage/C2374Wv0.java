package defpackage;

/* JADX INFO: renamed from: Wv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2374Wv0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C2374Wv0(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final C2374Wv0 a(long j, long j2, long j3, long j4) {
        return new C2374Wv0(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2374Wv0)) {
            return false;
        }
        C2374Wv0 c2374Wv0 = (C2374Wv0) obj;
        return C8427vM.c(this.a, c2374Wv0.a) && C8427vM.c(this.b, c2374Wv0.b) && C8427vM.c(this.c, c2374Wv0.c) && C8427vM.c(this.d, c2374Wv0.d);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
