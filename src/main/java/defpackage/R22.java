package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class R22 {
    public final Q22 a;
    public final Q22 b;
    public final boolean c;

    public R22(Q22 q22, Q22 q23, boolean z) {
        this.a = q22;
        this.b = q23;
        this.c = z;
    }

    public static R22 a(R22 r22, Q22 q22, Q22 q23, boolean z, int i) {
        if ((i & 1) != 0) {
            q22 = r22.a;
        }
        if ((i & 2) != 0) {
            q23 = r22.b;
        }
        if ((i & 4) != 0) {
            z = r22.c;
        }
        r22.getClass();
        return new R22(q22, q23, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R22)) {
            return false;
        }
        R22 r22 = (R22) obj;
        return AbstractC2894ag3.b(this.a, r22.a) && AbstractC2894ag3.b(this.b, r22.b) && this.c == r22.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.a + ", end=" + this.b + ", handlesCrossed=" + this.c + ')';
    }
}
