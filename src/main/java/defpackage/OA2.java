package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class OA2 {
    public static final OA2 c = new OA2(2, false);
    public static final OA2 d = new OA2(1, true);
    public final int a;
    public final boolean b;

    public OA2(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OA2)) {
            return false;
        }
        OA2 oa2 = (OA2) obj;
        return this.a == oa2.a && this.b == oa2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        if (equals(c)) {
            return "TextMotion.Static";
        }
        return equals(d) ? "TextMotion.Animated" : "Invalid";
    }
}
