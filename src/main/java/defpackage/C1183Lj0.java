package defpackage;

/* JADX INFO: renamed from: Lj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1183Lj0 extends AbstractC6612oa3 {
    public final long a;
    public final EnumC4642hD b;

    public C1183Lj0(long j, EnumC4642hD enumC4642hD) {
        this.a = j;
        this.b = enumC4642hD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1183Lj0)) {
            return false;
        }
        C1183Lj0 c1183Lj0 = (C1183Lj0) obj;
        return this.a == c1183Lj0.a && this.b == c1183Lj0.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Pace(waitMs=" + this.a + ", why=" + this.b + ")";
    }
}
