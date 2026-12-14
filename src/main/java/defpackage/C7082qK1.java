package defpackage;

/* JADX INFO: renamed from: qK1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7082qK1 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;

    public C7082qK1(String str, String str2, long j, long j2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7082qK1)) {
            return false;
        }
        C7082qK1 c7082qK1 = (C7082qK1) obj;
        return AbstractC2894ag3.b(this.a, c7082qK1.a) && AbstractC2894ag3.b(this.b, c7082qK1.b) && this.c == c7082qK1.c && this.d == c7082qK1.d && this.e == c7082qK1.e && this.f == c7082qK1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + AbstractC0707Gu0.q(this.e, PU1.b(this.d, PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(prompt=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", atMs=");
        sb.append(this.c);
        sb.append(", turnMark=");
        sb.append(this.d);
        sb.append(", left=");
        sb.append(this.e);
        sb.append(", weekLimit=");
        return AbstractC3708dj.l(sb, this.f, ")");
    }
}
