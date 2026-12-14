package defpackage;

/* JADX INFO: renamed from: rV1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7393rV1 {
    public static final C7393rV1 c = new C7393rV1(CV1.R, null);
    public final CV1 a;
    public final GV1 b;

    public C7393rV1(CV1 cv1, GV1 gv1) {
        this.a = cv1;
        this.b = gv1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7393rV1)) {
            return false;
        }
        C7393rV1 c7393rV1 = (C7393rV1) obj;
        return this.a == c7393rV1.a && this.b == c7393rV1.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        GV1 gv1 = this.b;
        return iHashCode + (gv1 == null ? 0 : gv1.hashCode());
    }

    public final String toString() {
        return "RingCaller(face=" + this.a + ", kind=" + this.b + ")";
    }
}
