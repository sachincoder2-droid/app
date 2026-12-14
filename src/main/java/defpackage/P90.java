package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class P90 {
    public final N90 a;
    public final C3401cb0 b;

    public P90(N90 n90, C3401cb0 c3401cb0) {
        this.a = n90;
        this.b = c3401cb0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P90)) {
            return false;
        }
        P90 p90 = (P90) obj;
        return AbstractC2894ag3.b(this.a, p90.a) && AbstractC2894ag3.b(this.b, p90.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Seen(face=" + this.a + ", verdict=" + this.b + ")";
    }
}
