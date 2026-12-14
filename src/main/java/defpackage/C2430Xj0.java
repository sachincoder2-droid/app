package defpackage;

/* JADX INFO: renamed from: Xj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2430Xj0 extends AbstractC4248fk0 {
    public final int f;
    public final boolean g;

    public C2430Xj0(int i, boolean z) {
        super(EnumC4642hD.X);
        this.f = i;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2430Xj0)) {
            return false;
        }
        C2430Xj0 c2430Xj0 = (C2430Xj0) obj;
        return this.f == c2430Xj0.f && this.g == c2430Xj0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + (Integer.hashCode(this.f) * 31);
    }

    public final String toString() {
        return "ModelGone(status=" + this.f + ", notOnTier=" + this.g + ")";
    }
}
