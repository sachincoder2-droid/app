package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class FP1 extends GP1 {
    public final IP1 a;
    public final Xf3 b;

    public FP1(IP1 ip1, Xf3 xf3) {
        this.a = ip1;
        this.b = xf3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FP1)) {
            return false;
        }
        FP1 fp1 = (FP1) obj;
        return AbstractC2894ag3.b(this.a, fp1.a) && AbstractC2894ag3.b(this.b, fp1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(video=" + this.a + ", which=" + this.b + ")";
    }
}
