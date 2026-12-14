package defpackage;

/* JADX INFO: renamed from: Ta2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1980Ta2 {
    public final String a;
    public final int b;
    public final long c;
    public final long d;
    public final boolean e;

    public C1980Ta2(int i, long j, long j2, String str, boolean z) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1980Ta2)) {
            return false;
        }
        C1980Ta2 c1980Ta2 = (C1980Ta2) obj;
        return AbstractC2894ag3.b(this.a, c1980Ta2.a) && this.b == c1980Ta2.b && this.c == c1980Ta2.c && this.d == c1980Ta2.d && this.e == c1980Ta2.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + PU1.b(this.d, PU1.b(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Collection(name=");
        sb.append(this.a);
        sb.append(", docs=");
        sb.append(this.b);
        sb.append(", bytes=");
        sb.append(this.c);
        sb.append(", lastMs=");
        sb.append(this.d);
        sb.append(", private=");
        return PU1.e(sb, this.e, ")");
    }
}
