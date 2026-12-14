package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NF1 {
    public final SF1 a;
    public final String b;

    public NF1(SF1 sf1, String str) {
        this.a = sf1;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NF1)) {
            return false;
        }
        NF1 nf1 = (NF1) obj;
        return AbstractC2894ag3.b(this.a, nf1.a) && AbstractC2894ag3.b(this.b, nf1.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Opened(reply=" + this.a + ", room=" + this.b + ")";
    }
}
