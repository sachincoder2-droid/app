package defpackage;

/* JADX INFO: renamed from: dP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3620dP0 {
    public final String a;
    public final String b;
    public final long c;
    public final int d;

    public C3620dP0(int i, long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3620dP0)) {
            return false;
        }
        C3620dP0 c3620dP0 = (C3620dP0) obj;
        return AbstractC2894ag3.b(this.a, c3620dP0.a) && AbstractC2894ag3.b(this.b, c3620dP0.b) && this.c == c3620dP0.c && this.d == c3620dP0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + PU1.b(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Want(token=");
        sb.append(this.a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", offset=");
        sb.append(this.c);
        sb.append(", max=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
