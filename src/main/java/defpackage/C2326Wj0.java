package defpackage;

/* JADX INFO: renamed from: Wj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2326Wj0 extends AbstractC4248fk0 {
    public final Long f;
    public final Long g;

    public C2326Wj0(Long l, Long l2) {
        super(EnumC4642hD.Q);
        this.f = l;
        this.g = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2326Wj0)) {
            return false;
        }
        C2326Wj0 c2326Wj0 = (C2326Wj0) obj;
        return AbstractC2894ag3.b(this.f, c2326Wj0.f) && AbstractC2894ag3.b(this.g, c2326Wj0.g);
    }

    public final int hashCode() {
        Long l = this.f;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.g;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "MinuteQuota(retryMs=" + this.f + ", limit=" + this.g + ")";
    }
}
