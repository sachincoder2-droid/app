package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SY1 extends AbstractC5575kh3 {
    public final UY1 a;
    public final long b;

    public SY1(UY1 uy1, long j) {
        this.a = uy1;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SY1)) {
            return false;
        }
        SY1 sy1 = (SY1) obj;
        return AbstractC2894ag3.b(this.a, sy1.a) && this.b == sy1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ours(job=" + this.a + ", triggerAt=" + this.b + ")";
    }
}
