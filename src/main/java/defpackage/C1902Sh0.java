package defpackage;

/* JADX INFO: renamed from: Sh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1902Sh0 {
    public final String a;
    public final boolean b;
    public final int c;
    public final double d;
    public final boolean e;

    public C1902Sh0(String str, boolean z, int i, double d, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = d;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1902Sh0)) {
            return false;
        }
        C1902Sh0 c1902Sh0 = (C1902Sh0) obj;
        return AbstractC2894ag3.b(this.a, c1902Sh0.a) && this.b == c1902Sh0.b && this.c == c1902Sh0.c && Double.compare(this.d, c1902Sh0.d) == 0 && this.e == c1902Sh0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC7055qD2.h(this.d, AbstractC0707Gu0.q(this.c, AbstractC7055qD2.i(this.a.hashCode() * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(id=");
        sb.append(this.a);
        sb.append(", vision=");
        sb.append(this.b);
        sb.append(", context=");
        sb.append(this.c);
        sb.append(", score=");
        sb.append(this.d);
        sb.append(", router=");
        return PU1.e(sb, this.e, ")");
    }
}
