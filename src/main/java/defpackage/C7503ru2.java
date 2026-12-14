package defpackage;

/* JADX INFO: renamed from: ru2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7503ru2 extends AbstractC8575vu2 {
    public final String a;
    public final C0584Fp1 b;
    public final long c;

    public C7503ru2(String str, C0584Fp1 c0584Fp1, long j) {
        this.a = str;
        this.b = c0584Fp1;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7503ru2)) {
            return false;
        }
        C7503ru2 c7503ru2 = (C7503ru2) obj;
        return AbstractC2894ag3.b(this.a, c7503ru2.a) && AbstractC2894ag3.b(this.b, c7503ru2.b) && this.c == c7503ru2.c;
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
