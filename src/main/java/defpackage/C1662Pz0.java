package defpackage;

/* JADX INFO: renamed from: Pz0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1662Pz0 {
    public final String a;
    public final XI1 b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final Integer g;

    public C1662Pz0(String str, XI1 xi1, String str2, String str3, int i, String str4, Integer num) {
        this.a = str;
        this.b = xi1;
        this.c = str2;
        this.d = str3;
        this.e = i;
        this.f = str4;
        this.g = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1662Pz0)) {
            return false;
        }
        C1662Pz0 c1662Pz0 = (C1662Pz0) obj;
        return AbstractC2894ag3.b(this.a, c1662Pz0.a) && AbstractC2894ag3.b(this.b, c1662Pz0.b) && AbstractC2894ag3.b(this.c, c1662Pz0.c) && AbstractC2894ag3.b(this.d, c1662Pz0.d) && this.e == c1662Pz0.e && AbstractC2894ag3.b(this.f, c1662Pz0.f) && AbstractC2894ag3.b(this.g, c1662Pz0.g);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.e, AbstractC9355yo2.d(AbstractC9355yo2.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31), 31);
        String str = this.f;
        int iHashCode = (iQ + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.g;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "IncomingInvite(invite=" + this.a + ", from=" + this.b + ", game=" + this.c + ", optionsJson=" + this.d + ", expiresInSec=" + this.e + ", room=" + this.f + ", size=" + this.g + ")";
    }
}
