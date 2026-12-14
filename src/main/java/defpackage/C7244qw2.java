package defpackage;

/* JADX INFO: renamed from: qw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7244qw2 {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public C7244qw2(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
    }

    public static C7244qw2 a(C7244qw2 c7244qw2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i3) {
        int i4 = (i3 & 1) != 0 ? c7244qw2.a : i;
        int i5 = (i3 & 2) != 0 ? c7244qw2.b : i2;
        boolean z6 = (i3 & 4) != 0 ? c7244qw2.c : z;
        boolean z7 = (i3 & 8) != 0 ? c7244qw2.d : z2;
        boolean z8 = (i3 & 16) != 0 ? c7244qw2.e : z3;
        boolean z9 = (i3 & 32) != 0 ? c7244qw2.f : z4;
        boolean z10 = (i3 & 64) != 0 ? c7244qw2.g : z5;
        c7244qw2.getClass();
        return new C7244qw2(i4, i5, z6, z7, z8, z9, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7244qw2)) {
            return false;
        }
        C7244qw2 c7244qw2 = (C7244qw2) obj;
        return this.a == c7244qw2.a && this.b == c7244qw2.b && this.c == c7244qw2.c && this.d == c7244qw2.d && this.e == c7244qw2.e && this.f == c7244qw2.f && this.g == c7244qw2.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Style(fg=");
        sb.append(this.a);
        sb.append(", bg=");
        sb.append(this.b);
        sb.append(", bold=");
        sb.append(this.c);
        sb.append(", dim=");
        sb.append(this.d);
        sb.append(", italic=");
        sb.append(this.e);
        sb.append(", underline=");
        sb.append(this.f);
        sb.append(", inverse=");
        return PU1.e(sb, this.g, ")");
    }
}
