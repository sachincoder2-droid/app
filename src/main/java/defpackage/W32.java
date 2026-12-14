package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W32 implements Z32 {
    public final float a;
    public final C2729a42 b;

    public W32(float f, C2729a42 c2729a42) {
        this.a = f;
        this.b = c2729a42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W32)) {
            return false;
        }
        W32 w32 = (W32) obj;
        return Float.compare(this.a, w32.a) == 0 && AbstractC2894ag3.b(this.b, w32.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Hold(progress=" + this.a + ", face=" + this.b + ")";
    }
}
