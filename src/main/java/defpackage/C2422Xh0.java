package defpackage;

/* JADX INFO: renamed from: Xh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2422Xh0 {
    public final C2221Vj a;
    public final EnumC2318Wh0 b;
    public final int c;
    public final boolean d;

    public C2422Xh0(C2221Vj c2221Vj, EnumC2318Wh0 enumC2318Wh0, int i, boolean z) {
        this.a = c2221Vj;
        this.b = enumC2318Wh0;
        this.c = i;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2422Xh0)) {
            return false;
        }
        C2422Xh0 c2422Xh0 = (C2422Xh0) obj;
        return AbstractC2894ag3.b(this.a, c2422Xh0.a) && this.b == c2422Xh0.b && this.c == c2422Xh0.c && this.d == c2422Xh0.d;
    }

    public final int hashCode() {
        C2221Vj c2221Vj = this.a;
        int iHashCode = (c2221Vj == null ? 0 : c2221Vj.hashCode()) * 31;
        EnumC2318Wh0 enumC2318Wh0 = this.b;
        return Boolean.hashCode(this.d) + AbstractC0707Gu0.q(this.c, (iHashCode + (enumC2318Wh0 != null ? enumC2318Wh0.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Outcome(pick=");
        sb.append(this.a);
        sb.append(", trouble=");
        sb.append(this.b);
        sb.append(", probes=");
        sb.append(this.c);
        sb.append(", changed=");
        return PU1.e(sb, this.d, ")");
    }
}
