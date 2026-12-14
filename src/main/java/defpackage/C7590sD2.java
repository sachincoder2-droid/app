package defpackage;

/* JADX INFO: renamed from: sD2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7590sD2 {
    public final long a;
    public final long b;
    public final Boolean c;

    public C7590sD2(long j, long j2, Boolean bool) {
        this.a = j;
        this.b = j2;
        this.c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7590sD2)) {
            return false;
        }
        C7590sD2 c7590sD2 = (C7590sD2) obj;
        return this.a == c7590sD2.a && this.b == c7590sD2.b && AbstractC2894ag3.b(this.c, c7590sD2.c);
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, Long.hashCode(this.a) * 31, 31);
        Boolean bool = this.c;
        return iB + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "FirstArmAsk(turnMark=" + this.a + ", at=" + this.b + ", godMode=" + this.c + ")";
    }
}
