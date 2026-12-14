package defpackage;

/* JADX INFO: renamed from: wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8796wj {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public C8796wj(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8796wj)) {
            return false;
        }
        C8796wj c8796wj = (C8796wj) obj;
        return this.a == c8796wj.a && this.b == c8796wj.b && this.c == c8796wj.c && this.d == c8796wj.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC7055qD2.i(AbstractC7055qD2.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Available(bluetooth=");
        sb.append(this.a);
        sb.append(", wired=");
        sb.append(this.b);
        sb.append(", speaker=");
        sb.append(this.c);
        sb.append(", earpiece=");
        return PU1.e(sb, this.d, ")");
    }
}
