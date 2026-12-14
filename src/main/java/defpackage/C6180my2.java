package defpackage;

/* JADX INFO: renamed from: my2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6180my2 {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final String h;

    public C6180my2(String str, String str2, int i, boolean z, boolean z2, boolean z3, String str3, String str4, int i2) {
        z = (i2 & 8) != 0 ? false : z;
        z2 = (i2 & 16) != 0 ? false : z2;
        z3 = (i2 & 32) != 0 ? false : z3;
        str3 = (i2 & 64) != 0 ? null : str3;
        str4 = (i2 & 128) != 0 ? null : str4;
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = str3;
        this.h = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6180my2)) {
            return false;
        }
        C6180my2 c6180my2 = (C6180my2) obj;
        return AbstractC2894ag3.b(this.a, c6180my2.a) && AbstractC2894ag3.b(this.b, c6180my2.b) && this.c == c6180my2.c && this.d == c6180my2.d && this.e == c6180my2.e && this.f == c6180my2.f && AbstractC2894ag3.b(this.g, c6180my2.g) && AbstractC2894ag3.b(this.h, c6180my2.h);
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC7055qD2.i(AbstractC0707Gu0.q(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Step(label=");
        sb.append(this.a);
        sb.append(", command=");
        sb.append(this.b);
        sb.append(", minutes=");
        sb.append(this.c);
        sb.append(", optional=");
        sb.append(this.d);
        sb.append(", inUbuntu=");
        sb.append(this.e);
        sb.append(", background=");
        sb.append(this.f);
        sb.append(", okLine=");
        sb.append(this.g);
        sb.append(", failPrefix=");
        return NK.h(sb, this.h, ")");
    }
}
