package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DA {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public DA(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DA)) {
            return false;
        }
        DA da = (DA) obj;
        return C8427vM.c(this.a, da.a) && C8427vM.c(this.b, da.b) && C8427vM.c(this.c, da.c) && C8427vM.c(this.d, da.d);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.d) + PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
