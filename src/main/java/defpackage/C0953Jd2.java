package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Jd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0953Jd2 {
    public final String a;
    public final int b;
    public final List c;
    public final boolean d;

    public C0953Jd2(String str, int i, List list, boolean z) {
        this.a = str;
        this.b = i;
        this.c = list;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0953Jd2)) {
            return false;
        }
        C0953Jd2 c0953Jd2 = (C0953Jd2) obj;
        return AbstractC2894ag3.b(this.a, c0953Jd2.a) && this.b == c0953Jd2.b && AbstractC2894ag3.b(this.c, c0953Jd2.c) && this.d == c0953Jd2.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC9355yo2.e(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PatternReport(description=");
        sb.append(this.a);
        sb.append(", switched=");
        sb.append(this.b);
        sb.append(", failed=");
        sb.append(this.c);
        sb.append(", stopped=");
        return PU1.e(sb, this.d, ")");
    }
}
