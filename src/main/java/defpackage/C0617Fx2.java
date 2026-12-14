package defpackage;

/* JADX INFO: renamed from: Fx2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0617Fx2 {
    public final boolean a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public C0617Fx2(boolean z, long j, boolean z2, boolean z3, int i) {
        this.a = z;
        this.b = j;
        this.c = z2;
        this.d = z3;
        this.e = i;
    }

    public static C0617Fx2 a(C0617Fx2 c0617Fx2, int i, int i2) {
        boolean z = (i2 & 1) != 0 ? c0617Fx2.a : false;
        if ((i2 & 16) != 0) {
            i = c0617Fx2.e;
        }
        return new C0617Fx2(z, c0617Fx2.b, c0617Fx2.c, c0617Fx2.d, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0617Fx2)) {
            return false;
        }
        C0617Fx2 c0617Fx2 = (C0617Fx2) obj;
        return this.a == c0617Fx2.a && this.b == c0617Fx2.b && this.c == c0617Fx2.c && this.d == c0617Fx2.d && this.e == c0617Fx2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Asked(granted=");
        sb.append(this.a);
        sb.append(", tookMs=");
        sb.append(this.b);
        sb.append(", rationaleBefore=");
        sb.append(this.c);
        sb.append(", rationaleAfter=");
        sb.append(this.d);
        sb.append(", refusedBefore=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
