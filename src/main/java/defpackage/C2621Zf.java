package defpackage;

/* JADX INFO: renamed from: Zf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2621Zf {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public C2621Zf(int i, long j, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2621Zf)) {
            return false;
        }
        C2621Zf c2621Zf = (C2621Zf) obj;
        return AbstractC2894ag3.b(this.a, c2621Zf.a) && AbstractC2894ag3.b(this.b, c2621Zf.b) && AbstractC2894ag3.b(this.c, c2621Zf.c) && this.d == c2621Zf.d && this.e == c2621Zf.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + PU1.b(this.d, AbstractC9355yo2.d(AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Taught(phrase=");
        sb.append(this.a);
        sb.append(", pkg=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", learnedAt=");
        sb.append(this.d);
        sb.append(", uses=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
