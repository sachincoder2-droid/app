package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AC2 {
    public final int a;
    public final int b;
    public final String c;
    public final int d;
    public final String e;
    public final boolean f;
    public final String g;
    public final boolean h;

    public AC2(int i, int i2, String str, int i3, String str2, boolean z, String str3, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = i3;
        this.e = str2;
        this.f = z;
        this.g = str3;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AC2)) {
            return false;
        }
        AC2 ac2 = (AC2) obj;
        return this.a == ac2.a && this.b == ac2.b && AbstractC2894ag3.b(this.c, ac2.c) && this.d == ac2.d && AbstractC2894ag3.b(this.e, ac2.e) && this.f == ac2.f && AbstractC2894ag3.b(this.g, ac2.g) && this.h == ac2.h;
    }

    public final int hashCode() {
        int i = AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC0707Gu0.j(this.d, AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31), this.c, 31), 31), this.e, 31), 31, this.f);
        String str = this.g;
        return Boolean.hashCode(this.h) + ((i + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Site(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", kind=");
        int i = this.d;
        if (i != 1) {
            str = i != 2 ? "null" : "RESPONSE";
        } else {
            str = "CALL";
        }
        sb.append(str);
        sb.append(", shape=");
        sb.append(this.e);
        sb.append(", closed=");
        sb.append(this.f);
        sb.append(", body=");
        sb.append(this.g);
        sb.append(", callSyntax=");
        return PU1.e(sb, this.h, ")");
    }
}
