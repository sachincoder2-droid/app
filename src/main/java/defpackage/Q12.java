package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q12 {
    public final boolean a;
    public final List b;
    public final List c;
    public final O12 d;
    public final double e;
    public final int f;
    public final boolean g;

    public Q12(boolean z, List list, List list2, O12 o12, double d, int i, boolean z2) {
        this.a = z;
        this.b = list;
        this.c = list2;
        this.d = o12;
        this.e = d;
        this.f = i;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q12)) {
            return false;
        }
        Q12 q12 = (Q12) obj;
        return this.a == q12.a && AbstractC2894ag3.b(this.b, q12.b) && AbstractC2894ag3.b(this.c, q12.c) && this.d == q12.d && Double.compare(this.e, q12.e) == 0 && this.f == q12.f && this.g == q12.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC0707Gu0.q(this.f, AbstractC7055qD2.h(this.e, (this.d.hashCode() + AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, Boolean.hashCode(this.a) * 31, 31), 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(found=");
        sb.append(this.a);
        sb.append(", hits=");
        sb.append(this.b);
        sb.append(", nearest=");
        sb.append(this.c);
        sb.append(", mode=");
        sb.append(this.d);
        sb.append(", topZ=");
        sb.append(this.e);
        sb.append(", pending=");
        sb.append(this.f);
        sb.append(", late=");
        return PU1.e(sb, this.g, ")");
    }
}
