package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class RS2 extends TS2 {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final EnumC8978xP2 f;

    public RS2(String str, boolean z, boolean z2, boolean z3, String str2, EnumC8978xP2 enumC8978xP2, int i) {
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        z3 = (i & 8) != 0 ? false : z3;
        str2 = (i & 16) != 0 ? null : str2;
        enumC8978xP2 = (i & 32) != 0 ? null : enumC8978xP2;
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = str2;
        this.f = enumC8978xP2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RS2)) {
            return false;
        }
        RS2 rs2 = (RS2) obj;
        return AbstractC2894ag3.b(this.a, rs2.a) && this.b == rs2.b && this.c == rs2.c && this.d == rs2.d && AbstractC2894ag3.b(this.e, rs2.e) && this.f == rs2.f;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        String str = this.e;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        EnumC8978xP2 enumC8978xP2 = this.f;
        return iHashCode + (enumC8978xP2 != null ? enumC8978xP2.hashCode() : 0);
    }

    public final String toString() {
        return "Fail(message=" + this.a + ", needsInput=" + this.b + ", notFound=" + this.c + ", ambiguous=" + this.d + ", reason=" + this.e + ", kind=" + this.f + ")";
    }
}
