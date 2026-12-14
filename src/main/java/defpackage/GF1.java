package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GF1 {
    public final String a;
    public final SF1 b;

    public GF1(SF1 sf1, String str) {
        this.a = str;
        this.b = sf1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GF1)) {
            return false;
        }
        GF1 gf1 = (GF1) obj;
        return AbstractC2894ag3.b(this.a, gf1.a) && AbstractC2894ag3.b(this.b, gf1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        SF1 sf1 = this.b;
        return iHashCode + (sf1 == null ? 0 : sf1.hashCode());
    }

    public final String toString() {
        return "AcceptOutcome(inviteId=" + this.a + ", reply=" + this.b + ")";
    }
}
