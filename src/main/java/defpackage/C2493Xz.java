package defpackage;

/* JADX INFO: renamed from: Xz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2493Xz {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final C9632zr e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public C2493Xz(int i, String str, String str2, String str3, C9632zr c9632zr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = c9632zr;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
    }

    public static C2493Xz a(C2493Xz c2493Xz, int i) {
        String str = c2493Xz.b;
        String str2 = c2493Xz.c;
        String str3 = c2493Xz.d;
        C9632zr c9632zr = c2493Xz.e;
        boolean z = c2493Xz.f;
        boolean z2 = c2493Xz.g;
        boolean z3 = c2493Xz.h;
        boolean z4 = c2493Xz.i;
        boolean z5 = c2493Xz.j;
        c2493Xz.getClass();
        return new C2493Xz(i, str, str2, str3, c9632zr, z, z2, z3, z4, z5);
    }

    public final boolean b() {
        return this.f || this.g;
    }

    public final String c() {
        String string;
        String string2;
        String str = null;
        String str2 = this.b;
        if (str2 != null && (string2 = AbstractC5868ln2.s0(str2).toString()) != null) {
            if (string2.length() == 0) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        String str3 = this.c;
        if (str3 != null && (string = AbstractC5868ln2.s0(str3).toString()) != null && string.length() != 0) {
            str = string;
        }
        return str == null ? "(no label)" : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2493Xz)) {
            return false;
        }
        C2493Xz c2493Xz = (C2493Xz) obj;
        return this.a == c2493Xz.a && AbstractC2894ag3.b(this.b, c2493Xz.b) && AbstractC2894ag3.b(this.c, c2493Xz.c) && AbstractC2894ag3.b(this.d, c2493Xz.d) && AbstractC2894ag3.b(this.e, c2493Xz.e) && this.f == c2493Xz.f && this.g == c2493Xz.g && this.h == c2493Xz.h && this.i == c2493Xz.i && this.j == c2493Xz.j;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return Boolean.hashCode(this.j) + AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i((this.e.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(handle=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", desc=");
        sb.append(this.c);
        sb.append(", idHint=");
        sb.append(this.d);
        sb.append(", box=");
        sb.append(this.e);
        sb.append(", clickable=");
        sb.append(this.f);
        sb.append(", editable=");
        sb.append(this.g);
        sb.append(", enabled=");
        sb.append(this.h);
        sb.append(", checkable=");
        sb.append(this.i);
        sb.append(", checked=");
        return PU1.e(sb, this.j, ")");
    }
}
