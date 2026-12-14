package defpackage;

/* JADX INFO: renamed from: Mj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1286Mj0 extends AbstractC6612oa3 {
    public final EnumC4642hD a;
    public final long b;

    public C1286Mj0(long j, EnumC4642hD enumC4642hD) {
        this.a = enumC4642hD;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1286Mj0)) {
            return false;
        }
        C1286Mj0 c1286Mj0 = (C1286Mj0) obj;
        return this.a == c1286Mj0.a && this.b == c1286Mj0.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Skip(why=" + this.a + ", untilMs=" + this.b + ")";
    }
}
