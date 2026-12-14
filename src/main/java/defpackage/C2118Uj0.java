package defpackage;

/* JADX INFO: renamed from: Uj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2118Uj0 extends AbstractC4248fk0 {
    public final Long f;

    public C2118Uj0(Long l) {
        super(EnumC4642hD.P);
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2118Uj0) && AbstractC2894ag3.b(this.f, ((C2118Uj0) obj).f);
    }

    public final int hashCode() {
        Long l = this.f;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        return "DayQuota(limit=" + this.f + ")";
    }
}
