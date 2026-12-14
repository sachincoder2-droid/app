package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class V32 implements Z32 {
    public final EnumC2997b42 a;
    public final C2729a42 b;

    public V32(EnumC2997b42 enumC2997b42, C2729a42 c2729a42) {
        this.a = enumC2997b42;
        this.b = c2729a42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V32)) {
            return false;
        }
        V32 v32 = (V32) obj;
        return this.a == v32.a && AbstractC2894ag3.b(this.b, v32.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        C2729a42 c2729a42 = this.b;
        return iHashCode + (c2729a42 == null ? 0 : c2729a42.hashCode());
    }

    public final String toString() {
        return "Hint(problem=" + this.a + ", face=" + this.b + ")";
    }
}
