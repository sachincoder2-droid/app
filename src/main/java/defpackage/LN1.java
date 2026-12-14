package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LN1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public LN1(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof LN1)) {
            return false;
        }
        LN1 ln1 = (LN1) obj;
        return C8427vM.c(this.a, ln1.a) && C8427vM.c(this.b, ln1.b) && C8427vM.c(this.c, ln1.c) && C8427vM.c(this.d, ln1.d);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
