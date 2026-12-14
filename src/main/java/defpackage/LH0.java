package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LH0 {
    public final MH0 a;
    public final boolean b;

    public LH0(MH0 mh0, boolean z) {
        this.a = mh0;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LH0)) {
            return false;
        }
        LH0 lh0 = (LH0) obj;
        return this.a == lh0.a && this.b == lh0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Judged(lang=");
        sb.append(this.a);
        sb.append(", locked=");
        return PU1.e(sb, this.b, ")");
    }
}
