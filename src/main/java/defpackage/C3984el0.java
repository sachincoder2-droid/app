package defpackage;

/* JADX INFO: renamed from: el0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3984el0 extends AbstractC4788hl0 {
    public final int a;
    public final String b;
    public final String c;
    public final Long d;
    public final Long e;

    public C3984el0(int i, String str, String str2, Long l, Long l2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = l;
        this.e = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3984el0)) {
            return false;
        }
        C3984el0 c3984el0 = (C3984el0) obj;
        return this.a == c3984el0.a && AbstractC2894ag3.b(this.b, c3984el0.b) && AbstractC2894ag3.b(this.c, c3984el0.c) && AbstractC2894ag3.b(this.d, c3984el0.d) && AbstractC2894ag3.b(this.e, c3984el0.e);
    }

    public final int hashCode() {
        int iD = AbstractC9355yo2.d(Integer.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "Failed(code=" + this.a + ", body=" + this.b + ", rateRemaining=" + this.c + ", rateReset=" + this.d + ", retryAfter=" + this.e + ")";
    }
}
