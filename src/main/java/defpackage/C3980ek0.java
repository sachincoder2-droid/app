package defpackage;

/* JADX INFO: renamed from: ek0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3980ek0 extends AbstractC4248fk0 {
    public final Long f;

    public C3980ek0(Long l) {
        super(EnumC4642hD.S);
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3980ek0) && AbstractC2894ag3.b(this.f, ((C3980ek0) obj).f);
    }

    public final int hashCode() {
        Long l = this.f;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "UnknownQuota(retryMs=" + this.f + ")";
    }
}
