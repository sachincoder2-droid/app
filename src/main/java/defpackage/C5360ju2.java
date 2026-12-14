package defpackage;

/* JADX INFO: renamed from: ju2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5360ju2 extends Y73 {
    public final String a;
    public final C0584Fp1 b;
    public final long c;

    public C5360ju2(String str, C0584Fp1 c0584Fp1, long j) {
        this.a = str;
        this.b = c0584Fp1;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5360ju2)) {
            return false;
        }
        C5360ju2 c5360ju2 = (C5360ju2) obj;
        return AbstractC2894ag3.b(this.a, c5360ju2.a) && AbstractC2894ag3.b(this.b, c5360ju2.b) && this.c == c5360ju2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offered(offerId=");
        sb.append(this.a);
        sb.append(", offer=");
        sb.append(this.b);
        sb.append(", expiresAtMs=");
        return AbstractC3708dj.i(this.c, ")", sb);
    }
}
