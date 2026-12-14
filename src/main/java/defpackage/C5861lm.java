package defpackage;

/* JADX INFO: renamed from: lm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5861lm {
    public final C6129mm a;
    public final int b;

    public C5861lm(C6129mm c6129mm, int i) {
        if (c6129mm == null) {
            throw new NullPointerException("Null quality");
        }
        this.a = c6129mm;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5861lm)) {
            return false;
        }
        C5861lm c5861lm = (C5861lm) obj;
        return this.a.equals(c5861lm.a) && this.b == c5861lm.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QualityRatio{quality=");
        sb.append(this.a);
        sb.append(", aspectRatio=");
        return AbstractC3708dj.l(sb, this.b, "}");
    }
}
