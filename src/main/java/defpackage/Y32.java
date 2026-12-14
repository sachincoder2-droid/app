package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Y32 implements Z32 {
    public final C2729a42 a;

    public Y32(C2729a42 c2729a42) {
        this.a = c2729a42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Y32) && AbstractC2894ag3.b(this.a, ((Y32) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Shoot(face=" + this.a + ")";
    }
}
