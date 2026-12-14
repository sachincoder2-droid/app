package defpackage;

/* JADX INFO: renamed from: Ml, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1293Ml {
    public static final C1293Ml c = new C1293Ml(C6129mm.i, 0);
    public final C6129mm a;
    public final int b;

    public C1293Ml(C6129mm c6129mm, int i) {
        if (c6129mm == null) {
            throw new NullPointerException("Null fallbackQuality");
        }
        this.a = c6129mm;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1293Ml)) {
            return false;
        }
        C1293Ml c1293Ml = (C1293Ml) obj;
        return this.a.equals(c1293Ml.a) && this.b == c1293Ml.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RuleStrategy{fallbackQuality=");
        sb.append(this.a);
        sb.append(", fallbackRule=");
        return AbstractC3708dj.l(sb, this.b, "}");
    }
}
