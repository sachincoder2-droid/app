package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VF1 extends XF1 {
    public final String a;
    public final long b;
    public final XI1 c;

    public VF1(String str, long j, XI1 xi1) {
        this.a = str;
        this.b = j;
        this.c = xi1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VF1)) {
            return false;
        }
        VF1 vf1 = (VF1) obj;
        return AbstractC2894ag3.b(this.a, vf1.a) && this.b == vf1.b && AbstractC2894ag3.b(this.c, vf1.c);
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        XI1 xi1 = this.c;
        return iB + (xi1 == null ? 0 : xi1.hashCode());
    }

    public final String toString() {
        return "Token(token=" + this.a + ", ttlMs=" + this.b + ", me=" + this.c + ")";
    }
}
