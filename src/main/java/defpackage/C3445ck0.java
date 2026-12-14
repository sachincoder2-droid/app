package defpackage;

/* JADX INFO: renamed from: ck0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3445ck0 extends AbstractC4248fk0 {
    public final boolean f;
    public final long g;

    public C3445ck0(long j, boolean z) {
        super(EnumC4642hD.U);
        this.f = z;
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3445ck0)) {
            return false;
        }
        C3445ck0 c3445ck0 = (C3445ck0) obj;
        return this.f == c3445ck0.f && this.g == c3445ck0.g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + (Boolean.hashCode(this.f) * 31);
    }

    public final String toString() {
        return "Slow(firstByte=" + this.f + ", afterMs=" + this.g + ")";
    }
}
