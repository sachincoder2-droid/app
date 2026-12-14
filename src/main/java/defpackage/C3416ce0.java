package defpackage;

/* JADX INFO: renamed from: ce0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3416ce0 {
    public final ZK1 a;
    public final double b;

    public C3416ce0(ZK1 zk1, double d) {
        this.a = zk1;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3416ce0)) {
            return false;
        }
        C3416ce0 c3416ce0 = (C3416ce0) obj;
        return AbstractC2894ag3.b(this.a, c3416ce0.a) && Double.compare(this.b, c3416ce0.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FiredAlert(alert=" + this.a + ", price=" + this.b + ")";
    }
}
