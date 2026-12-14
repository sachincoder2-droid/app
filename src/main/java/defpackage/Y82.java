package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Y82 {
    public final X82 a;
    public final String b;
    public final String c;
    public final List d;
    public final boolean e;
    public final boolean f;

    public Y82(X82 x82, String str, String str2, List list, boolean z, boolean z2, int i) {
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        this.a = x82;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y82)) {
            return false;
        }
        Y82 y82 = (Y82) obj;
        return this.a == y82.a && AbstractC2894ag3.b(this.b, y82.b) && AbstractC2894ag3.b(this.c, y82.c) && AbstractC2894ag3.b(this.d, y82.d) && this.e == y82.e && this.f == y82.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC7055qD2.i(AbstractC9355yo2.e(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(grant=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", why=");
        sb.append(this.c);
        sb.append(", permissions=");
        sb.append(this.d);
        sb.append(", required=");
        sb.append(this.e);
        sb.append(", anyOf=");
        return PU1.e(sb, this.f, ")");
    }
}
