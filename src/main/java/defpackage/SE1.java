package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SE1 {
    public final Bb3 a;
    public final OE1 b;
    public final boolean c;
    public final long d;

    public SE1(Bb3 bb3, OE1 oe1, boolean z, long j) {
        this.a = bb3;
        this.b = oe1;
        this.c = z;
        this.d = j;
    }

    public static SE1 a(SE1 se1, Bb3 bb3, OE1 oe1, boolean z, long j, int i) {
        if ((i & 1) != 0) {
            bb3 = se1.a;
        }
        Bb3 bb4 = bb3;
        if ((i & 2) != 0) {
            oe1 = se1.b;
        }
        OE1 oe2 = oe1;
        if ((i & 4) != 0) {
            z = se1.c;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            j = se1.d;
        }
        se1.getClass();
        return new SE1(bb4, oe2, z2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SE1)) {
            return false;
        }
        SE1 se1 = (SE1) obj;
        return AbstractC2894ag3.b(this.a, se1.a) && AbstractC2894ag3.b(this.b, se1.b) && this.c == se1.c && this.d == se1.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        OE1 oe1 = this.b;
        return Long.hashCode(this.d) + AbstractC7055qD2.i((iHashCode + (oe1 == null ? 0 : oe1.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "PlanView(outcome=" + this.a + ", status=" + this.b + ", asking=" + this.c + ", checkedAt=" + this.d + ")";
    }
}
