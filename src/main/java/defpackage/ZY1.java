package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ZY1 extends AbstractC6379nh3 {
    public final C7409rZ1 a;
    public final long b;
    public final int c;

    public ZY1(int i, long j, C7409rZ1 c7409rZ1) {
        this.a = c7409rZ1;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZY1)) {
            return false;
        }
        ZY1 zy1 = (ZY1) obj;
        return AbstractC2894ag3.b(this.a, zy1.a) && this.b == zy1.b && this.c == zy1.c;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.c) + PU1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Arm(task=" + this.a + ", at=" + this.b + ", notice=" + PU1.n(this.c) + ")";
    }
}
