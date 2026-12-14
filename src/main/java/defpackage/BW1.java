package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BW1 {
    public final FW1 a;
    public final Qg3 b;

    public BW1(FW1 fw1, Qg3 qg3) {
        this.a = fw1;
        this.b = qg3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BW1)) {
            return false;
        }
        BW1 bw1 = (BW1) obj;
        return AbstractC2894ag3.b(this.a, bw1.a) && AbstractC2894ag3.b(this.b, bw1.b);
    }

    public final int hashCode() {
        FW1 fw1 = this.a;
        return this.b.hashCode() + ((fw1 == null ? 0 : fw1.hashCode()) * 31);
    }

    public final String toString() {
        return "Result(room=" + this.a + ", outcome=" + this.b + ")";
    }
}
