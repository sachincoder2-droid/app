package defpackage;

/* JADX INFO: renamed from: Rw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1857Rw {
    public final String a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final int e;

    public C1857Rw(String str, long j, boolean z, boolean z2, int i) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857Rw)) {
            return false;
        }
        C1857Rw c1857Rw = (C1857Rw) obj;
        return AbstractC2894ag3.b(this.a, c1857Rw.a) && this.b == c1857Rw.b && this.c == c1857Rw.c && this.d == c1857Rw.d && this.e == c1857Rw.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC7055qD2.i(AbstractC7055qD2.i(PU1.b(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Seen(name=");
        sb.append(this.a);
        sb.append(", ms=");
        sb.append(this.b);
        sb.append(", turnBefore=");
        sb.append(this.c);
        sb.append(", generationBefore=");
        sb.append(this.d);
        sb.append(", nudged=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
