package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class S90 implements T90 {
    public final N90 a;
    public final U90 b;

    public S90(N90 n90, U90 u90) {
        this.a = n90;
        this.b = u90;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S90)) {
            return false;
        }
        S90 s90 = (S90) obj;
        return AbstractC2894ag3.b(this.a, s90.a) && AbstractC2894ag3.b(this.b, s90.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Take(face=" + this.a + ", pose=" + this.b + ")";
    }
}
