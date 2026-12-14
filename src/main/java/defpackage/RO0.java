package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RO0 {
    public final String a;
    public final Boolean b;
    public final String c;
    public final boolean d;

    public RO0(String str, Boolean bool, String str2, boolean z) {
        this.a = str;
        this.b = bool;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RO0)) {
            return false;
        }
        RO0 ro0 = (RO0) obj;
        return AbstractC2894ag3.b(this.a, ro0.a) && AbstractC2894ag3.b(this.b, ro0.b) && AbstractC2894ag3.b(this.c, ro0.c) && this.d == ro0.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return Boolean.hashCode(this.d) + AbstractC9355yo2.d((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31, this.c, 31);
    }

    public final String toString() {
        return "LiveLine(opponent=" + this.a + ", myTurn=" + this.b + ", turnName=" + this.c + ", group=" + this.d + ")";
    }
}
