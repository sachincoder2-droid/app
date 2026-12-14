package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OC2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public OC2(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof OC2)) {
            return false;
        }
        OC2 oc2 = (OC2) obj;
        return C8427vM.c(this.a, oc2.a) && C8427vM.c(this.b, oc2.b) && C8427vM.c(this.c, oc2.c) && C8427vM.c(this.d, oc2.d) && C8427vM.c(this.e, oc2.e);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, PU1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }
}
